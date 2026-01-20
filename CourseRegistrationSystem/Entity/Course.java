package Entity;
public class Course {
protected String code;
protected String title;


public Course() {
  this.code = "";
   this.title = "";}
   
public Course(String code, String title) {
  this.code = code;
   this.title = title;}
   
   
 public String getCode() { return code; }
  public String getTitle() { return title; }
    public String getType() { return "General"; }
	
@Override

public String toString() {
  return code + " - " + title;}}
