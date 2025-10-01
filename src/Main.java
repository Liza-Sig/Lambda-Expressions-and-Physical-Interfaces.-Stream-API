import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        System.out.println("______________________Задача 1______________________");

        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(8,6);
        int b = calc.minus.apply(15, 9);
        int c = calc.multiply.apply(3, 5);
        int k = calc.pow.apply(c);
        int z = calc.abs.apply(-46);
        calc.println.accept(a);
        calc.println.accept(b);
        calc.println.accept(c);
        calc.println.accept(k);
        calc.println.accept(z);

        int d = calc.devide.apply(a, b); //Деление с проверкой на ноль
        if(calc.isPositive.test(d)){
            calc.println.accept(d);
        } else {
            System.out.println("Результат не положительный");
        }
//        int a = calc.plus.apply(1, 2);
//        int b = calc.minus.apply(1,1);
//        int c = calc.devide.apply(a, b);
//        calc.println.accept(c);

        System.out.println("______________________Задача 2______________________");

        Worker.OnTaskDoneListener listener = System.out::println;
        Worker worker = new Worker(listener);
        worker.start();

        System.out.println("______________________Задача 3______________________");

        List<Integer> intList = Arrays.asList(1, 2 ,5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        List<Integer> list = new ArrayList<>();
        for (Integer x: intList){
            if (x > 0 && x % 2 == 0){
                list.add(x);
            }
        }
        list.sort(Comparator.naturalOrder());
        for (Integer x : list){
            System.out.println(x);
        }

        System.out.println("______________________Задача 4______________________");

        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> persons = new ArrayList<>();
        for (int i = 0; i < 10_000_000; i++) {
            persons.add(new Person(
                    names.get(new Random().nextInt(names.size())),
                    families.get(new Random().nextInt(families.size())),
                    new Random().nextInt(100),
                    Sex.values()[new Random().nextInt(Sex.values().length)],
                    Education.values()[new Random().nextInt(Education.values().length)])
            );
        }

        long minors = persons.stream()
                .filter(p -> p.getAge() < 18)
                .count();
        System.out.println("Несовершеннолетних: " + minors);

        List<String> conscripts = persons.stream()
                .filter(p -> p.getSex() == Sex.MAN)
                .filter(p -> p.getAge() >= 18 && p.getAge() < 27)
                .map(Person::getFamily)
                .collect(Collectors.toList());
        System.out.println("Призывников: " + conscripts.size());

        List<Person> ableBodied = persons.stream()
                .filter(p -> p.getEducation() == Education.HIGHER)
                .filter(p -> (p.getSex() == Sex.MAN && p.getAge() >= 18 && p.getAge() <= 65) ||
                (p.getSex() == Sex.WOMAN && p.getAge() >= 18 && p.getAge() <= 60)
                )
                .sorted(Comparator.comparing(Person::getFamily))
                .collect(Collectors.toList());
        System.out.println("Трудоспособные с высшим образованием: " + ableBodied.size());

    }
}
class Person {
    private String name;
    private String family;
    private Integer age;
    private Sex sex;
    private Education education;

    public Person(String name, String family, int age, Sex sex, Education education) {
        this.name = name;
        this.family = family;
        this.age = age;
        this.sex = sex;
        this.education = education;
    }

    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public Integer getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public Education getEducation() {
        return education;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", sex=" + sex +
                ", education=" + education +
                '}';
    }
}



