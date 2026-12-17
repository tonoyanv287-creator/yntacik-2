package system_desing;

class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        setPrice(price);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    @Override
    public String toString() {
        return title + " | " + author + " | $" + price;
    }
}

class Library {
    protected String libraryName;
    private Book[] books;
    private int count;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.books = new Book[10];
        this.count = 0;
    }

    public void addBook(Book book) {
        if (book != null && count < books.length) {
            books[count++] = book;
        } else {
            System.out.println("Library is full or book is null.");
        }
    }

    void showBooks() {
        System.out.println("\n=== " + libraryName + " ===");
        for (int idx = 0; idx < count; idx++) {
            System.out.println((idx + 1) + ". " + books[idx]);
        }
    }
}

class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void enroll(Course course) {
        if (course != null) {
            course.addStudent(this);
        }
    }
}

class Course {
    private String courseName;
    private int capacity;
    private Student[] students;
    private int count;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = Math.max(0, capacity);
        this.students = new Student[this.capacity];
        this.count = 0;
    }

    public String getCourseName() {
        return courseName;
    }

    void addStudent(Student student) {
        if (student == null) {
            return;
        }

        for (int i = 0; i < count; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println("Duplicate ID (" + student.getId() + ") in course: " + courseName);
                return;
            }
        }

        if (count >= capacity) {
            System.out.println("Course is full: " + courseName);
            return;
        }

        students[count++] = student;
        System.out.println(student.getName() + " enrolled in " + courseName);
    }
}

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = Math.max(0.0, salary);
    }

    public Employee(String name) {
        this(name, 0.0);
    }

    public void printInfo() {
        System.out.println("Employee: " + name + ", Salary: " + salary);
    }
}

public class OOP {
    public static void main(String[] args) {
        // 1. Book and Library
        Book b1 = new Book("Clean Code", "Robert C. Martin", 35.5);
        Book b2 = new Book("Atomic Habits", "James Clear", 20.0);
        Book b3 = new Book("Harry Potter", "J.K. Rowling", 25.5);
        Book b4 = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 18.0);
        Book b5 = new Book("The Alchemist", "Paulo Coelho", 15.0);

        Library central = new Library("Central Library");
        Library university = new Library("University Library");

        central.addBook(b1);
        central.addBook(b2);
        central.addBook(b3);

        university.addBook(b2);
        university.addBook(b4);
        university.addBook(b5);

        central.showBooks();
        university.showBooks();

        System.out.println();

        // 2. Student and Course
        Student s1 = new Student("Anna", 101);
        Student s2 = new Student("David", 102);
        Student s3 = new Student("Maria", 103);
        Student s4 = new Student("John", 104);
        Student s5 = new Student("Lily", 105);
        Student s6 = new Student("James", 101);

        Course javaCourse = new Course("Java Programming", 5);
        Course oopCourse = new Course("Object Oriented Programming", 5);

        s1.enroll(javaCourse);
        s2.enroll(javaCourse);
        s6.enroll(javaCourse);

        s3.enroll(oopCourse);
        s4.enroll(oopCourse);
        s5.enroll(oopCourse);
        s6.enroll(oopCourse);

        System.out.println();

        // 3. Employee
        Employee e1 = new Employee("Aram", 150000);
        Employee e2 = new Employee("Ani");
        Employee e3 = new Employee("Karen", 200000);

        e1.printInfo();
        e2.printInfo();
        e3.printInfo();
    }
}
