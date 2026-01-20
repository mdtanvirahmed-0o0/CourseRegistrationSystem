package GUI;
import Entity.*;
import Exceptions.DuplicateIdException;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;


public class CourseRegistrationSystemGUI extends JFrame {
private static final Color BG = new Color(131, 203, 235);     
private static final Color LIGHT = new Color(240, 252, 255);   
private static final Color SELECT_BG = new Color(60, 120, 160);

private JTextField tfId, tfName, tfDept;
private JTextField tfSearchId;
private DefaultListModel<Student> studentModel = new DefaultListModel<>();
private JList<Student> studentList = new JList<>(studentModel);
private DefaultListModel<Course> deptModel = new DefaultListModel<>();
private JList<Course> deptList = new JList<>(deptModel);
private DefaultListModel<Course> nonDeptModel = new DefaultListModel<>();
private JList<Course> nonDeptList = new JList<>(nonDeptModel);
private DefaultListModel<Course> regModel = new DefaultListModel<>();
private JList<Course> regList = new JList<>(regModel);
private final ArrayList<Student> students = new ArrayList<>();
private JLabel infoLabel = new JLabel("Select a student, then register subjects.");
private JComboBox<String> cbSemester;


public CourseRegistrationSystemGUI() {
setTitle("Course Registration System");
setSize(1020, 560);
setLocationRelativeTo(null);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
getContentPane().setBackground(BG);
setLayout(new BorderLayout(10, 10));
add(buildLeftPanel(), BorderLayout.WEST);
add(buildCenterPanel(), BorderLayout.CENTER);
add(buildBottomInfo(), BorderLayout.SOUTH);
preloadCourses();
setVisible(true);}

private JPanel buildLeftPanel() {
 JPanel left = new JPanel();
 left.setPreferredSize(new Dimension(340, 0));
 left.setLayout(new BorderLayout(8, 8));
 left.setBorder(BorderFactory.createTitledBorder(
 BorderFactory.createLineBorder(Color.BLACK, 1),
             "Students Info"));
left.setBackground(BG);
JPanel form = new JPanel(new GridLayout(3, 2, 6, 6));
form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
form.setBackground(BG);
tfId = new JTextField();
tfName = new JTextField();
tfDept = new JTextField();
tfId.setBackground(LIGHT);
tfName.setBackground(LIGHT);
tfDept.setBackground(LIGHT);
form.add(new JLabel("Student ID:"));
form.add(tfId);
form.add(new JLabel("Name:"));
form.add(tfName);
form.add(new JLabel("Department:"));
form.add(tfDept);

JPanel controlsWrap = new JPanel();
controlsWrap.setLayout(new BoxLayout(controlsWrap, BoxLayout.Y_AXIS));
controlsWrap.setBackground(BG);
JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
btnRow.setBackground(BG);
JButton btnAdd = new JButton("Add Student");
JButton btnRemove = new JButton("Remove Student");
JButton btnClear = new JButton("Clear");

btnAdd.addActionListener(e -> addStudent());
btnRemove.addActionListener(e -> removeStudent());
btnClear.addActionListener(e -> clearStudentFields());
btnRow.add(btnAdd);
btnRow.add(btnRemove);
btnRow.add(btnClear);
JPanel logoRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 2));
logoRow.setBackground(BG);
JLabel logoLabel = new JLabel();
loadLogo(logoLabel);
logoRow.add(logoLabel);


JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
searchRow.setBackground(BG);
tfSearchId = new JTextField(10);
tfSearchId.setBackground(LIGHT);
JButton btnSearch = new JButton("Search");
btnSearch.addActionListener(e -> searchStudent());
tfSearchId.addActionListener(e -> searchStudent());
searchRow.add(new JLabel("Search ID:"));
  searchRow.add(tfSearchId);
  searchRow.add(btnSearch);
  
controlsWrap.add(btnRow);

JPanel semRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
semRow.setBackground(BG);
semRow.add(new JLabel("Semester:"));

String[] semesters = {
        "Select Semester",
        "Spring 2026",
        "Summer 2026",
        "Fall 2026"
};

cbSemester = new JComboBox<>(semesters);

semRow.add(cbSemester);
JCheckBox cbUndergrad = new JCheckBox("Undergraduate");
cbUndergrad.setBackground(BG);
semRow.add(cbUndergrad);


controlsWrap.add(Box.createRigidArea(new Dimension(0, 5)));
controlsWrap.add(semRow);
controlsWrap.add(Box.createRigidArea(new Dimension(0, 5)));

controlsWrap.add(logoRow);

  
  
  controlsWrap.add(Box.createRigidArea(new Dimension(0, 4)));
controlsWrap.add(searchRow);
studentList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
studentList.addListSelectionListener(e -> {
if (!e.getValueIsAdjusting()) refreshRegisteredList();
});


JScrollPane sp = new JScrollPane(studentList);
sp.setPreferredSize(new Dimension(220, 140));

 sp.setBorder(BorderFactory.createTitledBorder("Student List"));
 studentList.setBackground(LIGHT);
 sp.getViewport().setBackground(LIGHT);
 studentList.setSelectionBackground(SELECT_BG);
 studentList.setSelectionForeground(Color.WHITE);
 left.add(form, BorderLayout.NORTH);
 left.add(controlsWrap, BorderLayout.CENTER);
 left.add(sp, BorderLayout.SOUTH);
 tfDept.addActionListener(e -> addStudent());
 return left;
 }
 
 
private void loadLogo(JLabel logoLabel) {
  try {
    File f = new File("Assets/logo.png");
 if (!f.exists()) {
 logoLabel.setText("Add logo: Assets/logo.png");
 return;
 }
 
ImageIcon icon = new ImageIcon("Assets/logo.png");
logoLabel.setIcon(icon);
logoLabel.setText("");
} catch (Exception e) {
logoLabel.setText("Logo load failed");
}
}


 private JPanel buildCenterPanel() {
JPanel center = new JPanel(new GridLayout(1, 3, 10, 10));
center.setBackground(BG);
center.add(buildCoursePanel("   Departmental Subjects", deptList));
center.add(buildCoursePanel("   Non-Departmental Subjects", nonDeptList));
center.add(buildRegisteredPanel());
 return center;
 }
 
 
 private JPanel buildCoursePanel(String title, JList<Course> list) {
	 
 JPanel p = new JPanel(new BorderLayout(6, 6));
 p.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 1),title));
 p.setBackground(BG);
 list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
 JScrollPane sp = new JScrollPane(list);
 JButton btnAdd = new JButton("Register Selected");
 btnAdd.addActionListener(e -> registerSelected(list));
 p.add(sp, BorderLayout.CENTER);
 p.add(btnAdd, BorderLayout.SOUTH);
 return p;
 }
   private JPanel buildRegisteredPanel() {
 JPanel p = new JPanel(new BorderLayout(6, 6));
 p.setBorder(BorderFactory.createTitledBorder(
 BorderFactory.createLineBorder(Color.BLACK, 1),
 "Registered Subjects"));
 
p.setBackground(BG);
regList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
JScrollPane sp = new JScrollPane(regList);
JButton btnRemoveCourse = new JButton("Remove Selected");
btnRemoveCourse.addActionListener(e -> removeSelectedRegistered());
p.add(sp, BorderLayout.CENTER);
p.add(btnRemoveCourse, BorderLayout.SOUTH);
return p;
}


  private JPanel buildBottomInfo() {
 JPanel p = new JPanel(new BorderLayout());
p.setBackground(BG);
infoLabel.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
p.add(infoLabel, BorderLayout.WEST); 
JLabel rightText = new JLabel("© 2026 Tanvir-Arafat .All rights reserved");
rightText.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
rightText.setFont(new Font("Arial", Font.PLAIN, 11));
p.add(rightText, BorderLayout.EAST); 
  return p;
}


    private void preloadCourses() {
deptModel.addElement(new DepartmentalCourse("CSC1102", "INTRODUCTION TO PROGRAMMING"));
deptModel.addElement(new DepartmentalCourse("CSC1103", "INTRODUCTION TO PROGRAMMING LAB"));
deptModel.addElement(new DepartmentalCourse("CSC1205", "OBJECT ORIENTED PROGRAMMING 1 (JAVA)"));
deptModel.addElement(new DepartmentalCourse("CSC2106", "DATA STRUCTURE"));
deptModel.addElement(new DepartmentalCourse("CSC2107", "DATA STRUCTURE LAB"));
deptModel.addElement(new DepartmentalCourse("CSC2108", "INTRODUCTION TO DATABASE"));
deptModel.addElement(new DepartmentalCourse("CSC2211", "ALGORITHMS"));
deptModel.addElement(new DepartmentalCourse("CSC2209", "OBJECT ORIENTED ANALYSIS AND DESIGN"));
deptModel.addElement(new DepartmentalCourse("CSC2210", "OBJECT ORIENTED PROGRAMMING 2"));
deptModel.addElement(new DepartmentalCourse("CSC3112", "SOFTWARE ENGINEERING"));
deptModel.addElement(new DepartmentalCourse("CSC3113", "THEORY OF COMPUTATION"));
deptModel.addElement(new DepartmentalCourse("CSC3215", "WEB TECHNOLOGY"));
deptModel.addElement(new DepartmentalCourse("CSC3216", "ARTIFICIAL INTELLIGENCE AND EXPERT SYS."));
deptModel.addElement(new DepartmentalCourse("CSC3216", "COMPILER DESIGN"));
deptModel.addElement(new DepartmentalCourse("CSC4118", "COMPUTER GRAPHICS"));
nonDeptModel.addElement(new NonDepartmentalCourse("MAT1101", "CALCULUS AND ANALYTICAL GEOMETRY"));
nonDeptModel.addElement(new NonDepartmentalCourse("MAT1203", "LINEAR ALGEBRA"));
nonDeptModel.addElement(new NonDepartmentalCourse("MAT2104", "PROBABILITY AND STATISTICS"));
nonDeptModel.addElement(new NonDepartmentalCourse("PHY1102", "PHYSICS I"));
nonDeptModel.addElement(new NonDepartmentalCourse("PHY1103", "PHYSICS I LAB"));
nonDeptModel.addElement(new NonDepartmentalCourse("PHY1204", "PHYSICS II"));
nonDeptModel.addElement(new NonDepartmentalCourse("PHY1205", "PHYSICS II LAB"));
nonDeptModel.addElement(new NonDepartmentalCourse("ENG1101", "ENGLISH COMPOSITION"));
nonDeptModel.addElement(new NonDepartmentalCourse("ENG1202", "BUSINESS COMMUNICATION"));
nonDeptModel.addElement(new NonDepartmentalCourse("ECO1101", "ECONOMICS"));
nonDeptModel.addElement(new NonDepartmentalCourse("MGT1201", "PRINCIPLES OF MANAGEMENT"));
nonDeptModel.addElement(new NonDepartmentalCourse("STA2102", "APPLIED STATISTICS"));
nonDeptModel.addElement(new NonDepartmentalCourse("HUM1101", "SOCIOLOGY"));
nonDeptModel.addElement(new NonDepartmentalCourse("HUM1202", "PSYCHOLOGY"));
nonDeptModel.addElement(new NonDepartmentalCourse("LAW1101", "CYBER LAW AND ETHICS"));
}


  private void addStudent() {
 try {
String id = tfId.getText().trim();
String name = tfName.getText().trim();
String dept = tfDept.getText().trim();
if (id.isEmpty() || name.isEmpty() || dept.isEmpty())
throw new IllegalArgumentException("All fields are required (ID, Name, Department).");
if (existsId(id)) throw new DuplicateIdException("Student ID already exists!");
Student s = new Student(id, name, dept);
students.add(s);
studentModel.addElement(s);
info("Added student: " + s.toString());
clearStudentFields();
} catch (DuplicateIdException ex) {
error(ex.getMessage());
} catch (Exception ex) {
 error(ex.getMessage());}}
 
 
private void removeStudent() {
 int idx = studentList.getSelectedIndex();
 if (idx == -1) {
 error("Select a student to remove.");
 return;
      }
 Student s = studentModel.get(idx);
students.removeIf(x -> x.getId().equalsIgnoreCase(s.getId()));
studentModel.remove(idx);
regModel.clear();
info("Removed student: " + s.toString());
 } 
 
 
     private void searchStudent() {
String id = tfSearchId.getText().trim();
if (id.isEmpty()) {
error("Enter an ID to search.");
return;}
   for (int i = 0; i < studentModel.size(); i++) {
Student s = studentModel.get(i);
if (s.getId().equalsIgnoreCase(id)) {
studentList.setSelectedIndex(i);
studentList.ensureIndexIsVisible(i);
info("Found: " + s.toString());
return;}}
  error("No student found with ID: " + id);}


private void clearStudentFields() {
tfId.setText("");
tfName.setText("");
tfDept.setText("");
tfId.requestFocus();
}


  private boolean existsId(String id) {
for (Student s : students) {
if (s.getId().equalsIgnoreCase(id)) return true;
}
return false;
}

private Student selectedStudent() {
return studentList.getSelectedValue();
}

private void registerSelected(JList<Course> list) {
Student s = selectedStudent();
if (s == null) {
error("Select a student first.");
return;}


   try {
java.util.List<Course> selected = list.getSelectedValuesList();
if (selected.isEmpty()) throw new IllegalArgumentException("Select at least one subject.");
for (Course c : selected) {
s.addCourse(c);
}
refreshRegisteredList();
info("Registered " + selected.size() + " subject(s) for " + s.getName());
} catch (Exception ex) {
error(ex.getMessage());
}
}


   private void removeSelectedRegistered() {
Student s = selectedStudent();
if (s == null) {
error("Select a student first.");
return;
}
java.util.List<Course> selected = regList.getSelectedValuesList();
if (selected.isEmpty()) {
error("Select registered subject(s) to remove.");
return;
}
for (Course c : selected) {
s.removeCourseByCode(c.getCode());
}
refreshRegisteredList();
info("Removed " + selected.size() + " subject(s) for " + s.getName());
}

 
   private void refreshRegisteredList() {
regModel.clear();
Student s = selectedStudent();
if (s == null) {
info("Select a student, then register subjects.");
return;
}
for (Course c : s.getRegistered()) {
regModel.addElement(c);
}
info("Selected: " + s.getName() + " | Registered: " + s.getRegistered().size());
}


    private void error(String msg) {
  JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
 infoLabel.setText("Error: " + msg);}
 
 
   private void info(String msg) {
  infoLabel.setText(msg);}}
