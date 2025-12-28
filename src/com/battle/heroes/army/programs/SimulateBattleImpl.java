package com.battle.heroes.army.programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {


    public PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {

        while (hasAliveUnits(playerArmy) && hasAliveUnits(computerArmy)) {

            List<Unit> queue = new ArrayList<>();

            for (Unit u : playerArmy.getUnits()) {
                if (u != null && u.isAlive()) queue.add(u);
            }
            for (Unit u : computerArmy.getUnits()) {
                if (u != null && u.isAlive()) queue.add(u);
            }

            queue.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());

            for (Unit attacker : queue) {
                if (attacker == null || !attacker.isAlive()) continue;

                Unit target = attacker.getProgram().attack();

                if (target != null && printBattleLog != null) {
                    printBattleLog.printBattleLog(attacker, target);
                }
            }
        }
    }

    private boolean hasAliveUnits(Army army) {
        if (army == null || army.getUnits() == null) return false;
        for (Unit u : army.getUnits()) {
            if (u != null && u.isAlive()) return true;
        }
        return false;
    }
}
