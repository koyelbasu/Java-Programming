package basics;

public class Strings {
    public static void main(String[] args) {
        String name = new String("Hello");
        System.out.println(name);
        int value = name.length();
        System.out.println(value);
        String lstring = name.toLowerCase();
        System.out.println(lstring);
        String ustring = name.toUpperCase();
        System.out.println(ustring);
        String trimmed = "   Hello   ";
        System.out.println(trimmed.trim());
        System.out.println(name.substring(2));
        System.out.println(name.replace('l', 'p'));
        System.out.println(name.startsWith("He"));
        System.out.println(name.endsWith("lo"));
        System.out.println(name.charAt(4));
        System.out.println(name.indexOf("l"));
        System.out.println(name.lastIndexOf("l"));
        System.out.println(name.equals("Hella"));
        System.out.println(name.equalsIgnoreCase("hello"));
}
}
