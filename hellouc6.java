class Main {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();
        
        for(int i= 0;i<args.length();i++){
            nameBuilder.append(args[i]).append(", ");
        }
        if (args.length() > 0){
            name = nameBuilder.substring(0, args.length() - 2);
        }
    }
}
