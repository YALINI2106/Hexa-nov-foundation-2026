package Assignment.main;

import Assignment.dao.LeagueDao;
import Assignment.dao.LeagueDaoImpl;
import Assignment.model.Player;
import Assignment.model.Team;
import Assignment.repository.LeagueRepository;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LeagueRepository repository = new LeagueRepository();
        LeagueDao leagueDao = new LeagueDaoImpl();

        List<Team> teams = repository.getTeams();
        List<Player> players = repository.getPlayers(teams);

        // Task 1: Build the map of team id to its players. Print it using a keySet() loop.
        System.out.println("=== 1. Players Grouped by Team ID ===");
        Map<Long, List<Player>> playersByTeam = leagueDao.groupPlayersByTeam(teams, players);
        for (Long teamId : playersByTeam.keySet()) {
            System.out.println("Team ID " + teamId + ": " + playersByTeam.get(teamId));
        }

        // Task 2: Build the map of team name to total runs. Print it.
        System.out.println("\n=== 2. Total Runs by Team ===");
        Map<String, Integer> totalRuns = leagueDao.totalRunsByTeam(teams, players);
        System.out.println(totalRuns);

        // Task 3: Print the top scorer of the league.
        System.out.println("\n=== 3. Top Scorer of the League ===");
        Player leagueTopScorer = leagueDao.getTopScorer(players);
        System.out.println(leagueTopScorer);

        // Task 4: Print the team with the highest total runs.
        System.out.println("\n=== 4. Winning Team ===");
        String winningTeam = leagueDao.getWinningTeam(totalRuns);
        System.out.println(winningTeam + " (" + totalRuns.get(winningTeam) + " runs)");

        // Task 5: Print the teams that have no players.
        System.out.println("\n=== 5. Teams with No Players ===");
        for (Team team : teams) {
            List<Player> teamPlayers = playersByTeam.get(team.getId());
            if (teamPlayers == null || teamPlayers.isEmpty()) {
                System.out.println(team.getName());
            }
        }

        // Task 6 (Bonus): Print the top scorer of each team.
        System.out.println("\n=== 6. Bonus: Top Scorer of Each Team ===");
        for (Team team : teams) {
            List<Player> teamPlayers = leagueDao.getPlayersByTeam(players, team.getId());
            Player teamTopScorer = leagueDao.getTopScorer(teamPlayers);
            if (teamTopScorer != null) {
                System.out.println(team.getName() + " -> " + teamTopScorer.getName() + " (" + teamTopScorer.getRuns() + " runs)");
            } else {
                System.out.println(team.getName() + " -> No players");
            }
        }
    }
}