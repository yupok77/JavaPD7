
class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }

  void print(Object o) {
    System.out.println(o);
  }

  void init() {

    String file = Input.readFile("Original.txt");

  
    String step1 = swapThree(file);
    print(step1);

    
    String step2 = encode(step1);
    print(step2);

    
    char[] letters = new char[26];
    char[] symbols = new char[26];
   
    letters[0] = 'a';
    letters[1] = 'b';
    letters[2] = 'c';
    letters[3] = 'd';
    letters[4] = 'e';
    letters[5] = 'f';
    letters[6] = 'g';
    letters[7] = 'h';
    letters[8] = 'i';
    letters[9] = 'j';
    letters[10] = 'k';
    letters[11] = 'l';
    letters[12] = 'm';
    letters[13] = 'n';
    letters[14] = 'o';
    letters[15] = 'p';
    letters[16] = 'q';
    letters[17] = 'r';
    letters[18] = 's';
    letters[19] = 't';
    letters[20] = 'u';
    letters[21] = 'v';
    letters[22] = 'w';
    letters[23] = 'x';
    letters[24] = 'y';
    letters[25] = 'z';

    symbols[0] = '\u2500';
    symbols[1] = '\u2501';
    symbols[2] = '\u2502';
    symbols[3] = '\u2503';
    symbols[4] = '\u2504';
    symbols[5] = '\u2505';
    symbols[6] = '\u2506';
    symbols[7] = '\u2507';
    symbols[8] = '\u2508';
    symbols[9] = '\u2509';
    symbols[10] = '\u250A';
    symbols[11] = '\u250B';
    symbols[12] = '\u250C';
    symbols[13] = '\u250D';
    symbols[14] = '\u250E';
    symbols[15] = '\u250F';
    symbols[16] = '\u2510';
    symbols[17] = '\u2511';
    symbols[18] = '\u2512';
   symbols[19] = '\u2513';
    symbols[20] = '\u2514';
    symbols[21] = '\u2515';
    symbols[22] = '\u2516';
    symbols[23] = '\u2517';
    symbols[24] = '\u2518';
    symbols[25] = '\u2519';

    String step3 = subEncryption(step2, letters, symbols);
    print(step3);

    Input.writeFile("Encode.txt", step3);


    
    String decode3 = subDecryption(step3, symbols, letters);
    print(decode3);

    
    String decode2 = decode(decode3);
    print(decode2);

    
   String decode1 = swapBack(decode2);
    print(decode1);

    Input.writeFile("Decode.txt",decode1);
  }


  
  String swapThree(String txt) {

    String bld = "";

    for (int i = 0; i + 2 < txt.length(); i += 3) {

      String one = txt.substring(i, i + 1);
      String two = txt.substring(i + 1, i + 2);
      String three = txt.substring(i + 2, i + 3);

      bld += three + two + one;
    }

   int left = txt.length() % 3;

    if (left == 1) {
      bld = bld + txt.substring(txt.length() - 1);
    }

    if (left == 2) {
      bld = bld + txt.substring(txt.length() - 2);
    }


    return bld;
  }

 
  String encode(String txt) {

    String bld = "";
    int ascii;
    char ch = '\0';

    for (int x = 0; x <= txt.length() - 1; x++) {

      ch = txt.charAt(x);
      ascii = (int)ch;

      int shift = x % 5 + 1;

      if (ascii >= 65 && ascii <= 90) {
        ascii += shift;

        if (ascii > 90)
          ascii -= 26;
      }
      else if (ascii >= 97 && ascii <= 122) {
        ascii += shift;

        if (ascii > 122)
          ascii -= 26;
      }

      bld += (char)ascii;
    }

    return bld;
  }


  String subEncryption(String s, char[] sub, char[] sub2) {

    String bld = "";

    for (int x = 0; x <= s.length() - 1; x++) {

      char ch = s.charAt(x);
      int index = indexOf(ch, sub);

      if (index != -1) {
        bld += sub2[index];
      }
      else {
        bld += ch;
      }
    }

    return bld;
  }


  String subDecryption(String s, char[] sub, char[] sub2) {

    String bld = "";

    for (int x = 0; x <= s.length() - 1; x++) {

      char ch = s.charAt(x);
      int index = indexOf(ch, sub);

      if (index != -1) {
        bld += sub2[index];
      }
      else {
        bld += ch;
      }
    }

    return bld;
  }


  
  String decode(String txt) {

    String bld = "";
    int ascii;
    char ch = '\0';

    for (int x = 0; x <= txt.length() - 1; x++) {

      ch = txt.charAt(x);
      ascii = (int)ch;

      int shift = x % 5 + 1;

      if (ascii >= 65 && ascii <= 90) {
        ascii -= shift;

        if (ascii < 65)
          ascii += 26;
      }
      else if (ascii >= 97 && ascii <= 122) {
        ascii -= shift;

        if (ascii < 97)
          ascii += 26;
      }

      bld += (char)ascii;
    }

    return bld;
  }


  
  String swapBack(String txt) {

    String bld = "";

    for (int i = 0; i + 2 < txt.length(); i += 3) {

      String one = txt.substring(i, i + 1);
      String two = txt.substring(i + 1, i + 2);
      String three = txt.substring(i + 2, i + 3);

      bld += three + two + one;
    }
  int left = txt.length() % 3;

  if (left == 1) {
    bld = bld + txt.substring(txt.length() - 1);
  }

  if (left == 2) {
   bld = bld + txt.substring(txt.length() - 2);
  }

 

return bld;
  }


  // Find character position in array
  int indexOf(char ch, char[] arry) {

    for (int x = 0; x <= arry.length - 1; x++) {

      if (arry[x] == ch) {
        return x;
      }
    }

    return -1;
  }

}

