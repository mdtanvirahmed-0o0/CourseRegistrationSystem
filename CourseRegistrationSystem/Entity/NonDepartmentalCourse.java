package Entity;


public class NonDepartmentalCourse extends Course {
public NonDepartmentalCourse(String code, String title) {
    super(code, title);}
	
	
@Override 

public String getType() {
     return "Non-Departmental";}}
