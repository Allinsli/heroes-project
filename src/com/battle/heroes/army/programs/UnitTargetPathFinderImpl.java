package com.battle.heroes.army.programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    private static final int[] DX = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DY = {-1, 0, 1, -1, 1, -1, 0, 1};

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        if (attackUnit == null || targetUnit == null) return Collections.emptyList();

        boolean[][] blocked = new boolean[WIDTH][HEIGHT];

        if (existingUnitList != null) {
            for (Unit unit : existingUnitList) {
                if (unit != null && unit.isAlive()) {
                    int x = unit.getxCoordinate();
                    int y = unit.getyCoordinate();
                    if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                        blocked[x][y] = true;
                    }
                }
            }
        }

        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();
        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();

        if (startX < 0 || startX >= WIDTH || startY < 0 || startY >= HEIGHT) return Collections.emptyList();
        if (targetX < 0 || targetX >= WIDTH || targetY < 0 || targetY >= HEIGHT) return Collections.emptyList();

        blocked[targetX][targetY] = false;

        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        Edge[][] parent = new Edge[WIDTH][HEIGHT];

        ArrayDeque<Edge> queue = new ArrayDeque<>();
        Edge start = new Edge(startX, startY);
        queue.add(start);
        visited[startX][startY] = true;

        while (!queue.isEmpty()) {
            Edge cur = queue.poll();

            if (cur.getX() == targetX && cur.getY() == targetY) {
                return buildPath(parent, cur);
            }

            for (int i = 0; i < 8; i++) {
                int nx = cur.getX() + DX[i];
                int ny = cur.getY() + DY[i];

                if (nx < 0 || ny < 0 || nx >= WIDTH || ny >= HEIGHT) continue;
                if (visited[nx][ny] || blocked[nx][ny]) continue;

                visited[nx][ny] = true;
                parent[nx][ny] = cur;
                queue.add(new Edge(nx, ny));
            }
        }

        return Collections.emptyList();
    }

    private List<Edge> buildPath(Edge[][] parent, Edge end) {
        List<Edge> path = new ArrayList<>();
        Edge cur = end;
        while (cur != null) {
            path.add(cur);
            cur = parent[cur.getX()][cur.getY()];
        }
        Collections.reverse(path);
        return path;
    }
}
