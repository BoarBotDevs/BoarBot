package dev.boarbot.util.boar;

import dev.boarbot.api.util.Configured;
import dev.boarbot.bot.config.RarityConfig;
import dev.boarbot.bot.config.items.BoarItemConfig;
import dev.boarbot.bot.config.prompts.PromptConfig;
import dev.boarbot.util.time.TimeUtil;

import java.util.*;
import java.util.stream.Collectors;

public final class BoarUtil implements Configured {
    public static String findRarityKey(String boarID) {
        for (String rarityKey : RARITIES.keySet()) {
            boolean boarNotExist = !Arrays.asList(RARITIES.get(rarityKey).getBoars()).contains(boarID);

            if (boarNotExist) {
                continue;
            }

            return rarityKey;
        }

        throw new IllegalArgumentException("Boar ID (%s) input does not exist".formatted(boarID));
    }

    public static String getPriorRarityKey(String rarityKey) {
        Iterator<String> iterator = RARITIES.keySet().iterator();
        String priorRarityKey = null;

        while (iterator.hasNext()) {
            String curRarityKey = iterator.next();

            if (curRarityKey.equals(rarityKey)) {
                break;
            }

            priorRarityKey = curRarityKey;
        }

        return priorRarityKey;
    }

    public static String getNextRarityKey(String rarityKey) {
        Iterator<String> iterator = RARITIES.keySet().iterator();

        while (!iterator.next().equals(rarityKey));

        return iterator.next();
    }

    public static String getHigherRarity(String rarity1, String rarity2) {
        for (String rarityID : RARITIES.keySet()) {
            if (rarity1 == null || rarityID.equals(rarity1)) {
                return rarity2;
            }

            if (rarity2 == null || rarityID.equals(rarity2)) {
                return rarity1;
            }
        }

        return rarity1;
    }

    public static List<String> getRandBoarIDs(long blessings, boolean isSkyblockGuild) {
        List<String> boarsObtained = new ArrayList<>();

        Map<String, Double> rarityWeights = new HashMap<>();
        double totalWeight = 0;

        for (String rarityKey : RARITIES.keySet()) {
            double weight = RARITIES.get(rarityKey).getWeight();
            double targetWeight = RARITIES.get(rarityKey).getTargetWeight();
            long blessingMidpoint = RARITIES.get(rarityKey).getBlessingMidpoint();

            if (BoarUtil.isRarityUnavailable(rarityKey, blessings)) {
                weight = 0;
                rarityWeights.put(rarityKey, weight);
                continue;
            }

            weight = BoarUtil.getAdjustedWeight(weight, targetWeight, blessingMidpoint, blessings);
            totalWeight += weight;
            rarityWeights.put(rarityKey, weight);
        }

        Map<String, Double> sortedWeights = rarityWeights.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())
            .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    Map.Entry::getValue,
                    (oldValue, newValue) -> oldValue, LinkedHashMap::new
                )
            );

        String lastWeightKey = sortedWeights.keySet().stream().toList().getLast();
        int numBoars = 1;

        for (int i=3; i<6; i++) {
            if (Math.random() < blessings / Math.pow(10, i)) {
                numBoars++;
            }
        }

        for (int i=0; i<numBoars; i++) {
            double randRarity = Math.random();
            double priorWeightTotal = 0;

            for (Map.Entry<String, Double> entry : sortedWeights.entrySet()) {
                double curRandNeeded = (entry.getValue() + priorWeightTotal) / totalWeight;

                if (randRarity > curRandNeeded && !entry.getKey().equals(lastWeightKey)) {
                    priorWeightTotal += entry.getValue();
                    continue;
                }

                String boarObtained = BoarUtil.findValid(entry.getKey(), isSkyblockGuild);
                boarsObtained.add(boarObtained);
                break;
            }
        }

        return boarsObtained;
    }

    private static boolean isRarityUnavailable(String rarityKey, long blessings) {
        boolean isWeightless = RARITIES.get(rarityKey).getWeight() == 0;
        boolean isCommonUnavailable = rarityKey.equals("common") && (TimeUtil.isHalloween() || TimeUtil.isChristmas());
        boolean isHalloweenUnavailable = rarityKey.equals("halloween") && !TimeUtil.isHalloween();
        boolean isChristmasUnavailable = rarityKey.equals("christmas") && !TimeUtil.isChristmas();
        boolean isTruthUnavailable = rarityKey.equals("truth") && blessings < 1000;

        return isWeightless || isCommonUnavailable || isHalloweenUnavailable || isChristmasUnavailable
            || isTruthUnavailable;
    }

    public static double getAdjustedWeight(double originalWeight, double targetWeight, long luckMidpoint, long luck) {
        return originalWeight + (targetWeight - originalWeight) * luck / (luck + luckMidpoint);
    }

    public static String findValid(String rarityKey, boolean isSkyblockGuild) {
        RarityConfig rarityConfig = RARITIES.get(rarityKey);

        double randBoar = Math.random();
        List<String> validBoars = new ArrayList<>();

        for (String boarID : rarityConfig.getBoars()) {
            BoarItemConfig boarConfig = BOARS.get(boarID);
            boolean blacklisted = boarConfig.isBlacklisted();
            boolean isSecret = boarConfig.isSecret();
            boolean isSkyblockBoar = boarConfig.isSB();

            if (blacklisted || isSecret || isSkyblockBoar && !isSkyblockGuild) {
                continue;
            }

            validBoars.add(boarID);
        }

        if (validBoars.isEmpty()) {
            throw new IllegalArgumentException("Unable to find a boar ID for rarity: " + rarityKey);
        }

        return validBoars.get((int) (randBoar * validBoars.size()));
    }

    public static String getTransmuted(String rarityKey, boolean isSkyblockGuild, int numTransmute) {
        if (numTransmute <= NUMS.getMaxTransmute()) {
            return BoarUtil.findValid(rarityKey, isSkyblockGuild);
        }

        long entropicMidpoint = NUMS.getEntropicMidpoint();
        double entropicFailWeight = getAdjustedWeight(NUMS.getEntropicFailWeight(),
            NUMS.getEntropicFailTargetWeight(), entropicMidpoint, numTransmute);
        double entropicSuccessWeight = getAdjustedWeight(NUMS.getEntropicSuccessWeight(),
            NUMS.getEntropicSuccessTargetWeight(), entropicMidpoint, numTransmute);
        double totalWeight = entropicFailWeight + entropicSuccessWeight;

        double entropicRoll = Math.random() * totalWeight;
        if (entropicRoll < entropicSuccessWeight) {
            return BoarUtil.findValid("anomalous", isSkyblockGuild);
        }

        return BoarUtil.findValid(rarityKey, isSkyblockGuild);
    }

    public static String getPromptStr(String promptID) {
        for (PromptConfig promptType : CONFIG.getPromptConfig().values()) {
            for (String prompt : promptType.getPrompts().keySet()) {
                if (promptID.equals(prompt)) {
                    return "%s - %s".formatted(promptType.getName(), promptType.getPrompts().get(prompt).getName());
                }
            }
        }

        return STRS.getUnavailable();
    }

    public static int getTotalUniques() {
        int num = 0;

        for (BoarItemConfig boar : BOARS.values()) {
            if (!boar.isBlacklisted()) {
                num++;
            }
        }

        return num;
    }

    public static int getNumRarityBoars(RarityConfig rarityConfig) {
        int num = 0;

        for (String boarID : rarityConfig.getBoars()) {
            if (!BOARS.get(boarID).isBlacklisted()) {
                num++;
            }
        }

        return num;
    }
}
