package com.battle.heroes.army.programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> result = new ArrayList<>();
        if (unitsByRow == null) return result;

        for (List<Unit> row : unitsByRow) {
            if (row == null || row.isEmpty()) continue;

            // В ряду берём крайнего живого юнита (а не просто [0] / [size-1])
            Unit best = null;

            if (isLeftArmyTarget) {
                // цель слева -> нужен "самый левый" живой, обычно это первый живой
                for (Unit u : row) {
                    if (u != null && u.isAlive()) { best = u; break; }
                }
            } else {
                // цель справа -> самый правый живой
                for (int i = row.size() - 1; i >= 0; i--) {
                    Unit u = row.get(i);
                    if (u != null && u.isAlive()) { best = u; break; }
                }
            }

            if (best != null) result.add(best);
        }

        return result;
    }
}
