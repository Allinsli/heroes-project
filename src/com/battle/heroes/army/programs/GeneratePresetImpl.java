package com.battle.heroes.army.programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    private static final int MAX_UNITS_PER_TYPE = 11;

    // Левая зона: x = 0..2, y = 0..20
    private static final int START_X = 0;
    private static final int COLS = 3;
    private static final int ROWS = 21;

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army army = new Army();
        if (unitList == null || unitList.isEmpty() || maxPoints <= 0) {
            army.setUnits(new ArrayList<>());
            army.setPoints(0);
            return army;
        }

        List<Unit> candidates = new ArrayList<>(unitList);
        candidates.sort((a, b) -> {
            double ea = (double) a.getBaseAttack() / Math.max(1, a.getCost());
            double eb = (double) b.getBaseAttack() / Math.max(1, b.getCost());
            return Double.compare(eb, ea);
        });

        List<int[]> slots = new ArrayList<>(COLS * ROWS);
        for (int y = 0; y < ROWS; y++) {
            for (int x = START_X; x < START_X + COLS; x++) {
                slots.add(new int[]{x, y});
            }
        }
        Collections.shuffle(slots, new Random());

        List<Unit> result = new ArrayList<>();
        Map<String, Integer> countByType = new HashMap<>();

        int points = 0;
        int slotIndex = 0;

        boolean added;
        do {
            added = false;

            for (Unit base : candidates) {
                if (base == null) continue;

                String type = base.getUnitType();
                int count = countByType.getOrDefault(type, 0);
                if (count >= MAX_UNITS_PER_TYPE) continue;

                int cost = base.getCost();
                if (points + cost > maxPoints) continue;

                if (slotIndex >= slots.size()) {

                    break;
                }

                int number = count + 1;
                String name = type + " " + number;

                int[] pos = slots.get(slotIndex++);
                int x = pos[0];
                int y = pos[1];

                Unit u = new Unit(
                        name,
                        base.getUnitType(),
                        base.getHealth(),
                        base.getBaseAttack(),
                        base.getCost(),
                        base.getAttackType(),
                        base.getAttackBonuses(),
                        base.getDefenceBonuses(),
                        x,
                        y
                );

                result.add(u);
                countByType.put(type, number);
                points += cost;
                added = true;
            }

        } while (added && points < maxPoints && slotIndex < slots.size());

        army.setUnits(result);
        army.setPoints(points);
        return army;
    }
}
