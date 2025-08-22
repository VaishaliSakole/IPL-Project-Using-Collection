package IPL_TEAMS;

public class players {
private String name;
private int jr_number;
private int runs;
private String Spacilization;
private String team_name;
public players(String name, int jr_number, int runs, String spacilization, String team_name) {
	super();
	this.name = name;
	this.jr_number = jr_number;
	this.runs = runs;
	Spacilization = spacilization;
	this.team_name = team_name;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getJr_number() {
	return jr_number;
}
public void setJr_number(int jr_number) {
	this.jr_number = jr_number;
}
public int getRuns() {
	return runs;
}
public void setRuns(int runs) {
	this.runs = runs;
}
public String getSpacilization() {
	return Spacilization;
}
public void setSpacilization(String spacilization) {
	Spacilization = spacilization;
}
public String getTeam_name() {
	return team_name;
}
public void setTeam_name(String team_name) {
	this.team_name = team_name;
}
@Override
public String toString() {
	return "players [name=" + name + ", jr_number=" + jr_number + ", runs=" + runs + ", Spacilization=" + Spacilization
			+ ", team_name=" + team_name + "]";
}

}
