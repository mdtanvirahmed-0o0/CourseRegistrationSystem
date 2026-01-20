package Entity;
import java.util.ArrayList;


public class Student {
private String id;
private String name;
private String department;
private final ArrayList<Course> registered = new ArrayList<>();
public Student() {}
public Student(String id, String name, String department) {
this.id = id;
this.name = name;
this.department = department;}


public String getId() { return id; }
public String getName() { return name; }
public String getDepartment() { return department; }
public ArrayList<Course> getRegistered() { return registered; }

public void addCourse(Course c) {
  for (Course x : registered) {
  if (x.getCode().equalsIgnoreCase(c.getCode())) return;
}
  registered.add(c);
}
public void removeCourseByCode(String code) {
    registered.removeIf(c -> c.getCode().equalsIgnoreCase(code));
  }

@Override

public String toString() {
return id + " - " + name + " (" + department + ")";}}
