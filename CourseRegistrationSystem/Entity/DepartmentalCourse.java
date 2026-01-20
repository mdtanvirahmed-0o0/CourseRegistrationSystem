package Entity;

public class DepartmentalCourse extends Course {
   public DepartmentalCourse(String code, String title) {
            super(code, title);}
@Override

public String getType() {
             return "Departmental";}}
