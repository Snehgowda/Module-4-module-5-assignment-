package module4;
public class StringCamparison {
        public static void main(String[] args) {

            String s = "Hello";
            s=s.concat(" World");

            StringBuilder sb = new StringBuilder("Hello");
            sb.append(" World");

            StringBuffer sf = new StringBuffer("Hello");
            sf.append(" World");

            System.out.println("String: " + s);
            System.out.println("StringBuilder: " + sb);
            System.out.println("StringBuffer: " + sf);
        }
    }

