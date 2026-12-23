class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
    char[] sub = new char[5];
    sub[0] = 'a';
    sub[1] = 'e';
    sub[2] = 'i';
    sub[3] = 'o';
    sub[4] = 'u';

    char[] sub2 = new char[5];
    sub2[0] = '\u2663';  // Club
    sub2[1] = '\u2660';  // Heart
    sub2[2] = '\u2665';  // Spade
    sub2[3] = '\u2666';  // Diamond
    sub2[4] = '\u2836';  // Bralle symbol

    print(indexOf('e',sub));
    print(indexOf('\u2836',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

  String Bookencryption(String s, char[] sub, char[] sub2){
  
    String bld="";
    char ch = txt.charAt();
    String ascii=(char)ch;

    
     if(ch == 65){
      bld+= "Apple";
    }
    else if(ch == 66){
      bld+= "Books";
    }
    else if(ch ==67){
      bld+= "Cake";
    }
    else if(ch == 68){
      bld+= "Door";
    }
    else if(ch ==69){
      bld+= "Engine";
    }
    else if(ch == 70){
      bld+= "Fiber";
    }
    else if(ch ==71){
      bld+= "Gas";
    }
    else if(ch == 72){
      bld+= "Hazard";
    }
    else if(ch ==73){
      bld+= "Ice";
    }
    else if(ch == 74){
      bld+= "Jewelry";
    }
    else if(ch ==75){
      bld+= "Knight";
    }
    else if(ch ==76){
      bld+= "Lamp";
    }
    else if(ch ==77){
      bld+= "Monitor";
    }
    else if(ch ==78){
      bld+= "Nut";
    }
    else if(ch ==79){
      bld+= "Orange";
    }
    else if(ch ==80){
      bld+= "Payment";
    }
    else if(ch ==81){
      bld+= "Queen";
    }
    else if(ch ==82){
      bld+= "Raise";
    }
    else if(ch ==83){
      bld+= "Same";
    }
    else if(ch ==84){
      bld+= "Train";
    }
    else if(ch ==85){
      bld+= "Umbrella";
    }
    else if(ch ==86){
      bld+= "Van";
    }
    else  if(ch ==87){
      bld+= "Wash";
    }
    else if(ch ==88){
      bld+= "Xylophone";
    }
    else if(ch ==89){
      bld+= "Yoyo";
    }
    else if(ch ==90){
      bld+= "Zombie";
    }
    else if(ch == 97){
      bld+= "apple";
    }
    else if(ch == 98){
      bld+= "books";
    }
    else if(ch ==99){
      bld+= "cake";
    }
    else if(ch == 100){
      bld+= "door";
    }
    else if(ch ==101){
      bld+= "engine";
    }
    else if(ch == 102){
      bld+= "fiber";
    }
    else if(ch ==103){
      bld+= "gas";
    }
    else if(ch == 104){
      bld+= "hazard";
    }
    else if(ch ==105){
      bld+= "ice";
    }
    else if(ch == 106){
      bld+= "jewelry";
    }
    else if(ch ==107){
      bld+= "knight";
    }
    else if(ch ==108){
      bld+= "lamp";
    }
    else if(ch ==109){
      bld+= "monitor";
    }
    else if(ch ==110){
      bld+= "nut";
    }
    else if(ch ==111){
      bld+= "orange";
    }
    else if(ch ==112){
      bld+= "payment";
    }
    else if(ch ==113){
      bld+= "queen";
    }
    else if(ch ==114){
      bld+= "raise";
    }
    else if(ch ==115){
      bld+= "same";
    }
    else if(ch ==116){
      bld+= "train";
    }
    else if(ch ==117){
      bld+= "umbrella";
    }
    else if(ch ==118){
      bld+= "van";
    }
    else if(ch ==119){
      bld+= "wash";
    }
    else if(ch ==120){
      bld+= "xylophone";
    }
    else if(ch ==121){
      bld+= "yoyo";
    }
    else if(ch ==122){
      bld+= "zombie";
    }
    bld+=(int)ascii;
    return bld;
  }
}
int ceaser_cipher(String txt){
  String bld = "";
  char ch = txt.charAt();
  String ascii = (char)ch;
  int ascii2 = ascii+=2;
  if(ascii2 > 90){
    ascii2 = ascii + 6;
    bld+= (int)ascii2;
  }
  else if(ascii2 > 122){
    ascii2 -- 56;
  bld+= (int)ascii2;
}

 
  return build;
}
String Binaryencryption(String s, char[] sub, char[] sub2){
  
    String bld="";
    char ch = txt.charAt();
    String ascii=(char)ch;

    
     if(ch == 65){
      bld+= "01000001 ";
    }
    else if(ch == 66){
      bld+= "01000010 ";
    }
    else if(ch ==67){
      bld+= "01000011 ";
    }
    else if(ch == 68){
      bld+= "01000100 ";
    }
    else if(ch ==69){
      bld+= "01000101 ";
    }
    else if(ch == 70){
      bld+= "01000110 ";
    }
    else if(ch ==71){
      bld+= "01000111 ";
    }
    else if(ch == 72){
      bld+= "01001000 ";
    }
    else if(ch ==73){
      bld+= "01001001 ";
    }
    else if(ch == 74){
      bld+= "01001010 ";
    }
    else if(ch ==75){
      bld+= "01001011 ";
    }
    else if(ch ==76){
      bld+= "01001100 ";
    }
    else if(ch ==77){
      bld+= "01001101 ";
    }
    else if(ch ==78){
      bld+= "01001110 ";
    }
    else if(ch ==79){
      bld+= "01001111 ";
    }
    else if(ch ==80){
      bld+= "01010000 ";
    }
    else if(ch ==81){
      bld+= "01010001 ";
    }
    else if(ch ==82){
      bld+= "01010010 ";
    }
    else  if(ch ==83){
      bld+= "01010011 ";
    }
    else if(ch ==84){
      bld+= "01010100 ";
    }
    else if(ch ==85){
      bld+= "01010101 ";
    }
    else if(ch ==86){
      bld+= "01010110 ";
    }
    else if(ch ==87){
      bld+= "01010111 ";
    }
    else if(ch ==88){
      bld+= "01011000 ";
    }
    else if(ch ==89){
      bld+= "01011001  ";
    }
    else if(ch ==90){
      bld+= "01011010  ";
    }
    else if(ch == 97){
      bld+= "01100001 ";
    }
    else if(ch == 98){
      bld+= "01100010 ";
    }
    else if(ch ==99){
      bld+= "01100011 ";
    }
    else  if(ch == 100){
      bld+= "01100100 ";
    }
    else if(ch ==101){
      bld+= "01100101 ";
    }
    else if(ch == 102){
      bld+= "01100110 ";
    }
    else if(ch ==103){
      bld+= "01100111 ";
    }
    else if(ch == 104){
      bld+= "01101000 ";
    }
    else if(ch ==105){
      bld+= "01101001 ";
    }
    else if(ch == 106){
      bld+= "01101010 ";
    }
    else if(ch ==107){
      bld+= "01101011 ";
    }
    else if(ch ==108){
      bld+= "01101100 ";
    }
    else if(ch ==109){
      bld+= "01101101 ";
    }
    else if(ch ==110){
      bld+= "01101110 ";
    }
    else if(ch ==111){
      bld+= "01101111 ";
    }
    else if(ch ==112){
      bld+= "01110000 ";
    }
    else if(ch ==113){
      bld+= "01110001 ";
    }
    else if(ch ==114){
      bld+= "01110010 ";
    }
    else if(ch ==115){
      bld+= "01110011 ";
    }
    else if(ch ==116){
      bld+= "01110100 ";
    }
    else if(ch ==117){
      bld+= "01110101 ";
    }
    else if(ch ==118){
      bld+= "01110110 ";
    }
    else if(ch ==119){
      bld+= "01110111 ";
    }
    else if(ch ==120){
      bld+= "01111000 ";
    }
    else if(ch ==121){
      bld+= "01111001 ";
    }
    else if(ch ==122){
      bld+= "01111010";
    }
    bld+=(int)ascii;
    return bld;
}
//ps cryptography is ceaser cipher because I will forget and cristopher might forget
//cipher for book cipher
//a = apple b = books c = cake d = door e= engine f = fiber g= gas h= hazard i = ice j= jewelry k= knight l= lamp m= monitor n=nut o=orange p=payment q=queen r=raise s=same t=train u=umbrella v=van w=wash x=xylophone y=yoyo z=zombie 
//A = Apple B = Books C = Cake D = Door E = Engine F = Fiber G = Gas H = Hazard I = Ice J = Jewelry K = Knight L = Lamp M = Monitor N = Nut O = Orange P = Payment Q = Queen R = Raise S = Same T = Train U = Umbrella V = Van W = Wash X = Xylophone Y = Yoyo Z = Zombie