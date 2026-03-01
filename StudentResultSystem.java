class Student {

	private String name;
	private int[] marks;

	public Student(String name, int marks[]) {

		System.out.println("in Construction!");

		this.name = name;
		this.marks = marks;
	}

	public String getName() {
		return name;
		
	}

	public void getHighestMarks() {
		int highestMark = 0;
		for(int m : marks) {
			if(m > highestMark) {
				highestMark = m;
			}
		}
		
		System.out.println("Highest marks obtained is: " + highestMark);
	}

	public void getAvg() {
		int totalMarks = 0;
		for(int m : marks) {
			totalMarks = totalMarks + m;
		}
		int marksAvg = totalMarks/marks.length;
		
		System.out.println("Average mark obtained is: " + marksAvg);
	}
}




public class StudentResultSystem {
	public static void main(String args[]) {

		Student obj1 = new Student("Stud1", new int[]{66, 67, 68, 69});
		Student obj2 = new Student("Stud2", new int[]{22, 33, 44, 55});
		Student obj3 = new Student("Stud3", new int[]{66, 77, 88, 99});

		Student[] stud = new Student[3];
		stud[0] = obj1;
		stud[1] = obj2;
		stud[2] = obj3;

		for(Student s : stud) {
			System.out.println("Name: " + s.getName);
			
		}
	}
}