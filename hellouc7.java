class Main {
    public static void main(String[] args) {
        if (args.length() > 0){
            name = String.join(", ", args);
            System.out.println(name);
        }
    }
}