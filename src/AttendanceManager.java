import java.util.ArrayList;

public class AttendanceManager implements Manage<Student> {
    ArrayList<Student> list = new ArrayList<>();

    public void add(Student s)               { list.add(s); }
    public void update(int index, Student s) { list.set(index, s); }
    public void delete(int index)            { list.remove(index); }
    public void display() {
        for (int i = 0; i < list.size(); i++)
            System.out.println((i+1) + ". ID : " + list.get(i).id + " , Tên sinh viên: " + list.get(i).name);
    }

    public int findById(int id) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).id == id) return i;
        return -1;
    }
}