package Assignment.dao;

import Assignment.model.Player;
import Assignment.model.Team;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LeagueDaoImpl implements LeagueDao {

    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long teamId) {
        List<Player> result = new ArrayList<>();
        for (Player player : pList) {
            if (player.getTeam() != null && player.getTeam().getId() == teamId) {
                result.add(player);
            }
        }
        return result;
    }

    @Override
    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {
        Map<Long, List<Player>> groupedMap = new LinkedHashMap<>();

        // Initialize every team with an empty list so teams with 0 players (e.g., Delhi Dynamos) are included
        for (Team team : tList) {
            groupedMap.put(team.getId(), new ArrayList<>());
        }

        // Populate players into their respective team list
        for (Player player : pList) {
            if (player.getTeam() != null) {
                long teamId = player.getTeam().getId();
                if (groupedMap.containsKey(teamId)) {
                    groupedMap.get(teamId).add(player);
                }
            }
        }
        return groupedMap;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList) {
        Map<String, Integer> totalsMap = new LinkedHashMap<>();

        // Initialize all teams with 0 runs
        for (Team team : tList) {
            totalsMap.put(team.getName(), 0);
        }

        // Add up runs for each player's team
        for (Player player : pList) {
            if (player.getTeam() != null) {
                String teamName = player.getTeam().getName();
                totalsMap.put(teamName, totalsMap.getOrDefault(teamName, 0) + player.getRuns());
            }
        }
        return totalsMap;
    }

    @Override
    public Player getTopScorer(List<Player> pList) {
        if (pList == null || pList.isEmpty()) {
            return null;
        }

        Player topScorer = pList.get(0);
        for (Player player : pList) {
            if (player.getRuns() > topScorer.getRuns()) {
                topScorer = player;
            }
        }
        return topScorer;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {
        String winningTeam = null;
        int maxRuns = -1;

        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            if (entry.getValue() > maxRuns) {
                maxRuns = entry.getValue();
                winningTeam = entry.getKey();
            }
        }
        return winningTeam;
    }
}
