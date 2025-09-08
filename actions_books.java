import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//Реализация собственного аналога HashSet
class MyHashSet<T> {
    private MyArrayList<T> elements;

    public MyHashSet() {
        this.elements = new MyArrayList<>();
    }

    public boolean insert(T element) {
        if (!contains(element)) {
            elements.add(element);
            return true;
        }
        return false;
    }

    public boolean remove(T element) {
        for (int i = 0; i < elements.size(); i++) {
            if (Objects.equals(elements.get(i), element)) {
                elements.remove(i);
                return true;
            }
        }
        return false;
    }

    private boolean contains(T element) {
        for (int i = 0; i < elements.size(); i++) {
            if (Objects.equals(elements.get(i), element)) {
                return true;
            }
        }
        return false;
    }
}

//Реализация аналога ArrayList
class MyArrayList<T> {
    private Object[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        data = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    public void add(T element) {
        ensureCapacity();
        data[size++] = element;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) data[index];
    }

    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        T removedElement = (T) data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removedElement;
    }

    public void addAll(MyArrayList<T> other) {
        for (int i = 0; i < other.size(); i++) {
            add(other.get(i));
        }
    }

    public int size() {
        return size;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            int newCapacity = data.length * 2;
            data = Arrays.copyOf(data, newCapacity);
        }
    }
}

class Book {
    private String title;
    private int pages;
    private int year;

    public Book(String title, int pages, int year) {
        this.title = title;
        this.pages = pages;
        this.year = year;
    }

    public int getPages() {
        return pages;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", pages=" + pages +
                ", year=" + year +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

class Student {
    private String name;
    private List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books.size() + "}";
    }
}

public class Main {
    public static void main(String[] args) {
        
        Book b1 = new Book("Java Programming", 800, 2005);
        Book b2 = new Book("Python Basics", 300, 2010);
        Book b3 = new Book("Algorithms", 500, 2002);
        Book b4 = new Book("Data Structures", 450, 1998);
        Book b5 = new Book("Machine Learning", 700, 2015);
        Book b6 = new Book("Web Development", 600, 2008);
        Book b7 = new Book("Database Systems", 900, 2003);
        Book b8 = new Book("Operating Systems", 550, 1999);
        Book b9 = new Book("Network Security", 400, 2012);
        Book b10 = new Book("Artificial Intelligence", 850, 2007);

        Student s1 = new Student("Alice", Arrays.asList(b1, b2, b3, b4, b5));
        Student s2 = new Student("Bob", Arrays.asList(b3, b4, b5, b6, b7));
        Student s3 = new Student("Charlie", Arrays.asList(b5, b6, b7, b8, b9));
        Student s4 = new Student("Diana", Arrays.asList(b7, b8, b9, b10, b1));

        List<Student> students = Arrays.asList(s1, s2, s3, s4);

        // Один стрим для выполнения всех требований
        students.stream()
                .peek(System.out::println)  // Вывести каждого студента
                .flatMap(student -> student.getBooks().stream())  // Получить книги всех студентов
                .sorted(Comparator.comparingInt(Book::getPages))  // Отсортировать по количеству страниц
                .distinct()  // Оставить только уникальные книги
                .filter(book -> book.getYear() > 2000)  // Фильтр: книги после 2000 года
                .limit(3)  // Ограничить до 3 элементов
                .map(Book::getYear)  // Получить годы выпуска
                .findFirst()  // Метод короткого замыкания - возвращает Optional
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),  // Вывести год, если есть
                        () -> System.out.println("Такая книга отсутствует")  // Иначе сообщение об отсутствии
                );

        //  Демонстрация работы MyHashSet и MyArrayList 
        System.out.println("\n=== Демонстрация MyArrayList ===");
        MyArrayList<String> list = new MyArrayList<>();
        list.add("Alpha");
        list.add("Beta");
        list.add("Gamma");
        System.out.println("Элементы: " + IntStream.range(0, list.size())
                .mapToObj(list::get)
                .collect(Collectors.joining(", "))); 

        list.remove(1); 
        System.out.println("После удаления индекса 1: " + list.get(0) + ", " + list.get(1)); 

        MyArrayList<String> more = new MyArrayList<>();
        more.add("Delta");
        more.add("Epsilon");
        list.addAll(more);
        System.out.println("После addAll: " + IntStream.range(0, list.size())
                .mapToObj(list::get)
                .collect(Collectors.joining(", "))); 


        System.out.println("\n=== Демонстрация MyHashSet ===");
        MyHashSet<String> set = new MyHashSet<>();
        System.out.println("Добавляем 'X', 'Y', 'X' (дубль игнорируется):");
        System.out.println("insert('X') → " + set.insert("X")); 
        System.out.println("insert('Y') → " + set.insert("Y")); 
        System.out.println("insert('X') → " + set.insert("X")); 
        
        System.out.println("Удаляем 'Y' → " + set.remove("Y")); 
        System.out.println("Удаляем 'Z' → " + set.remove("Z")); 
    }
}