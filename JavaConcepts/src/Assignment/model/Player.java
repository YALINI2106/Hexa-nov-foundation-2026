package Assignment.model;

public class Player {private long id;
    private String name;
    private int runs;
    private Team team;

    public Player() {
    }

    public Player(long id, String name, int runs, Team team) {
        this.id = id;
        this.name = name;
        this.runs = runs;
        this.team = team;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    @Override
    public String toString() {
        return "Player{id=" + id + ", name='" + name + "', runs=" + runs + ", team=" + (team != null ? team.getName() : "None") + "}";
    }
}
