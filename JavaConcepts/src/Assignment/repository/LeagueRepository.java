package Assignment.repository;

import Assignment.model.Player;
import Assignment.model.Team;

import java.util.ArrayList;
import java.util.List;

public class LeagueRepository {
    public List<Team> getTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team(1L, "Mumbai Strikers"));
        teams.add(new Team(2L, "Chennai Kings"));
        teams.add(new Team(3L, "Bengaluru Blasters"));
        teams.add(new Team(4L, "Delhi Dynamos"));
        return teams;
    }

    public List<Player> getPlayers(List<Team> teams) {
        // Fetch team references by index/id so Player objects point to the exact Team instances
        Team mumbai = teams.get(0);
        Team chennai = teams.get(1);
        Team bengaluru = teams.get(2);

        List<Player> players = new ArrayList<>();
        players.add(new Player(1L, "Rohan", 420, mumbai));
        players.add(new Player(2L, "Aman", 310, mumbai));
        players.add(new Player(3L, "Vikram", 530, chennai));
        players.add(new Player(4L, "Sanjay", 290, chennai));
        players.add(new Player(5L, "Farhan", 610, bengaluru));
        players.add(new Player(6L, "Dev", 180, bengaluru));
        players.add(new Player(7L, "Nikhil", 240, mumbai));

        return players;
    }
}
