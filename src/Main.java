public class Main {
    public static void main(String[] args){
        HashMap<Integer,String> students= new HashMap<>();
        students.put(12345,"Иванов Иван Иванович");
        students.put(67891,"Петров Петр Петрович ");
        students.put(23456,"Семёнов Семён Семёнович");
        students.put(34567,"Степанов Степан Степанович");

        System.out.println(students.get(12345));
        System.out.println(students.get(23456));

        students.put(23456,"Малинова Малина Малиновна");
        System.out.println(students.get(23456));
        students.remove(23456);
        System.out.println(students.get(23456));


    }
}
