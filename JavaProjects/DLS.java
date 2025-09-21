import java.util.Scanner;

class Team {
    private int runs;
    private int wickets;

    // public Team(int runs, int wickets) {
    // this.runs = runs;
    // this.wickets = wickets;
    // }

    public void setRun(int runs) {
        this.runs = runs;
    }

    public int getRuns() {
        return runs;
    }

    public void setWicket(int wickets) {
        this.wickets = wickets;
    }

    public int getWickets() {
        return wickets;
    }
}

class DLSCalculator {
    double totalOvers;
    double totalWickets;

    void firstTeamData(double overs, double wickets) {
        this.totalOvers = overs;
        this.totalWickets = wickets;
    }
    // private static final double A = 50.0;
    // private static final double B = 10.0;

    private double calculateResources(double consumeOvers, double remainWickets) {
        double resourceOvers = 100 * (1 - Math.exp(-consumeOvers / totalOvers));
        double resourceWickets = 100 * (1 - Math.exp(-remainWickets / totalWickets));
        double calResource = resourceOvers * resourceWickets / 100;
        return calResource;
    }

    public double calculateParScore(Team team1, Team team2, int oversRemaining) {
        double r1 = calculateResources(totalOvers, team1.getWickets()); // Full resources for team1
        double r2 = calculateResources(oversRemaining, team2.getWickets());
        double parScore = team1.getRuns() * (r2 / r1);
        return parScore;
    }

    public int calculateTarget(Team team1, Team team2, int oversRemaining) {
        double calParScore = calculateParScore(team1, team2, oversRemaining);
        return (int) Math.ceil(calParScore);
    }
}

public class DLS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total Runs Score By Team 1 :");
        int totalScoreOfTeam1 = sc.nextInt();

        System.out.println("Enter the Total Wickets Falls of Team 1 ;");
        int totalWicketsFallsOfTeam1 = sc.nextInt();

        System.out.println("Enter the Total Over Consume By Team 1 :");
        int totalOversConsumeByTeam1 = sc.nextInt();

        System.out.println("Enter the Total Wickets Falls of Team 2 :");
        int totalWicketfallsOfTeam2 = sc.nextInt();

        System.out.println("Enter the Total Overs Remain of Team 2");
        int totalOversRemainOfTeam2 = sc.nextInt();

        int totalWicketsRemainOfTeam1 = 10 - totalWicketsFallsOfTeam1;

        Team team1 = new Team();
        team1.setRun(totalScoreOfTeam1);
        team1.setWicket(totalWicketsRemainOfTeam1);

        Team team2 = new Team();
        team2.setWicket(totalWicketfallsOfTeam2);
        // Team team1 = new Team(totalScoreOfTeam1, totalWicketsRemainOfTeam1); // Team
        // 1 scores 250 runs
        // Team team2 = new Team(0, totalWicketfallsOfTeam2); // Team 2 with 5 wickets
        // down

        DLSCalculator calculator = new DLSCalculator();
        calculator.firstTeamData(totalOversConsumeByTeam1, totalWicketsRemainOfTeam1);

        int target = calculator.calculateTarget(team1, team2, totalOversRemainOfTeam2); // 25 overs remaining

        int balls = totalOversRemainOfTeam2 * 6;

        System.out.println("Target for Team 2: " + target + " Runs in " + balls + " Balls");
    }
}
