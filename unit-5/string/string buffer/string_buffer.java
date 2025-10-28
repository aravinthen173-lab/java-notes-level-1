class string_buffer {
    public static void main(String[] args) {
        // APPEND: Adds text at the end
        StringBuffer sb = new StringBuffer("welcome");
        sb.append(" Aravind");
        System.out.println("append: " + sb);

        // INSERT: Inserts text at a specific position
        sb = new StringBuffer("welcome");
        sb.insert(0, "hi! ");
        System.out.println("insert: " + sb);

        // REPLACE: Replaces part of the string
        sb = new StringBuffer("welcome");
        sb.replace(0, 4, "hello");
        System.out.println("replace: " + sb);

        // DELETE: Removes part of the string
        sb = new StringBuffer("welcome");
        sb.delete(0, 4);
        System.out.println("delete: " + sb);

        // REVERSE: Reverses the string
        sb = new StringBuffer("Hello");
        sb.reverse();
        System.out.println("reverse: " + sb);

        // LENGTH: Returns the number of characters
        sb = new StringBuffer("Hello");
        System.out.println("length: " + sb.length());
        

        // SETCHARAT: Sets a character at a specific index(alternative of replace)
        sb = new StringBuffer("welcome");
        sb.setCharAt(0, 'a');
        System.out.println("setCharAt: " + sb);

        // CHARAT: Gets the character at a specific index
        sb = new StringBuffer("welcome");
        System.out.println("charAt(2): " + sb.charAt(2));

        // SUBSTRING: Returns a substring (as String)
        sb = new StringBuffer("welcome");
        String sub = sb.substring(2, 5);
        System.out.println("substring(2,5): " + sub);

        // TOSTRING: Converts StringBuffer to String
        String str = sb.toString();
        System.out.println("toString: " + str);

        // CAPACITY: Shows current capacity  (default value : 16)add the no of char to 16
        System.out.println("capacity: " + sb.capacity());

        // TRIMTOSIZE: Trims capacity to current length
        sb.trimToSize();
        System.out.println("capacity after trimToSize: " + sb.capacity());
    }
}