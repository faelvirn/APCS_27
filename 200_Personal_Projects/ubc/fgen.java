import java.util.Random;

public class fgen {
    public static double abilityGen(){
        Random gen = new Random();

        double ability = gen.nextInt(1,100)+gen.nextInt(1,100)+gen.nextInt(1,100)+gen.nextInt(1,100)+gen.nextInt(1,100);
        ability = ability/2;
        return ability;
    }
    public static int ageGen(int number, int dice, double division, int mod){
        Random gen = new Random();
        int age = 0;
        for(int i = 0; i < number; i++){
            age = gen.nextInt(dice);
        }
        age = age/division;
        age = age - mod;
        if(age < -1){
            age = 0;
        }
        return (int) age;
    }
    public static int heightGen(int number, int dice, int mod){
        Random gen = new Random();
        int height = 0;
        for(int i = 0; i < number; i++){
            height = gen.nextInt(dice);
        }
        height = height+mod;
        return height;
    }
    public static int weightGen(int number, int dice, int mod){
        Random gen = new Random();
        int weight = 0;
        for(int i = 0; i < number; i++){
            weight = gen.nextInt(dice);
        }
        weight = weight+mod;
        return weight;
    }
  public static void main(String args[]) {
      //set up
      Random gen = new Random();
      
      int rnum = gen.nextInt(1,100);
      int gnum = gen.nextInt(1,100);
      int hnum;
      
      int ca = 10;
      int lp = 20;
      int pp = 0;
      int eth = 0;
      int mor = 0;
      int san = 0;
      int cho = 0;
      int mel = 0;
      int phe = 0;
      //strength
      double phyFit = abilityGen();
      double str = abilityGen();
      double bodAtt = abilityGen();
      double heal = abilityGen();
      int phy = (int) phyFit+ (int) str+ (int) bodAtt+ (int) heal;
      phy = phy/4;
      //charisma
      double fac = abilityGen();
      double voc = abilityGen();
      double kin = abilityGen();
      double rhe = abilityGen();
      int cha = (int) fac+ (int) voc+ (int) kin+ (int) rhe;
      cha = cha/4;
      //dexterity
      double handEye = abilityGen();
      double agil = abilityGen();
      double reaSpd = abilityGen();
      double enu = abilityGen();
      int dex = (int) handEye+ (int) agil+ (int) reaSpd+ (int) enu;
      dex = dex/4;
      //intelligence
      double lan = abilityGen();
      double math = abilityGen();
      double ana = abilityGen();
      double spa = abilityGen();
      int intel = (int) lan+ (int) math+ (int) ana+ (int) spa;
      intel = intel/4;
      //wisdom
      double dri = abilityGen();
      double inu = abilityGen();
      double comSen = abilityGen();
      double ref = abilityGen();
      int wis = (int) dri+ (int) inu+ (int) comSen+ (int) ref;
      wis = wis/4;
      
      //race
      String race;
      double age;
      if(rnum == 1){
            race = "Anakim";
            str = str + 100;
            handEye = handEye -30;
            agil = agil-25;
            reaSpd -= 20;
            lan += 5;
            math += 5;
            ana += 5;
            spa += 5;
            dri -= 5;
            inu -= 10;
            comSen -= 20;
            ref -= 10;
            ca = 11;
            lp = 27;
            pp = gen.nextInt(1, 20);
            eth -= 25;
            mor -= 50;
            san -= 25;
            mel -= 25;
            age = ageGen(4, 100, 2.5, 50);
            if(gnum < 52){
                hnum = heightGen(2, 20, 76);
            }
            else{
                hnum = heightGen(4,10, 68);
            }
        }
      else if(rnum < 17){
            race = "Bugbear";
            str += 50;
            bodAtt -= 20;
            fac -= 15;
            rhe -= 10;
            handEye -= 10;
            agil -= 10;
            enu -= 10;
            lan -= 10;
            math += 10;
            ana -= 10;
            spa += 5;
            dri += 10;
            ca = 12;
            lp = 25;
            eth += 25;
            mor -= 50;
            san -= 25;
            cho += 25;
            mel += 25;
            age = ageGen(4, 100, 3, 40);
            if(gnum < 52){
                hnum = heightGen(6, 8, 57);
            }
            else{
                hnum = heightGen(8, 6, 50);
            }
        }
      else if(rnum == 18 || rnum == 19){
            race = "Dwarf, Black";
            phyFit -= 10;
            bodAtt -= 15;
            heal += 10;
            fac -= 15;
            handEye += 5;
            agil -= 5;
            ana += 5;
            spa += 10;
            dri += 10;
            comSen += 10;
            mor -= 25;
            san -= 25;
            cho += 25;
            age = (int) abilityGen;
            if(gnum < 52){
                hnum = heightGen(6, 6, 27);
            }
            else{
                hnum = heightGen(8, 4, 27);
            }
        }
      else if(rnum == 20){
            race = "Dwarf, Brown";
            phyFit -= 10;
            bodAtt -= 15;
            heal += 10;
            fac -= 15;
            handEye += 5;
            agil -= 5;
            ana += 5;
            spa += 10;
            dri += 10;
            comSen += 10;
            age = (int) abilityGen;
            if(gnum < 52){
                hnum = heightGen(6, 6, 27);
            }
            else{
                hnum = heightGen(8, 4, 27);
            }
        }
      else if(rnum == 21){
            race = "Dwarf, White";
            phyFit -= 10;
            bodAtt -= 15;
            heal += 10;
            fac -= 15;
            handEye += 5;
            agil -= 5;
            ana += 5;
            spa += 10;
            dri += 10;
            comSen += 10;
            eth += 25;
            mor += 25;
            san += 25;
            cho -= 25;
            mel -= 25;
            age = (int) abilityGen;
            if(gnum < 52){
                hnum = heightGen(6, 6, 27);
            }
            else{
                hnum = heightGen(8, 4, 27);
            }
      }
      else if(rnum == 22){
          race = "Elf, Dark";
          phyFit += 5;
          str -= 60;
          bodAtt -= 10;
          heal += 10;
          fac -= 10;
          voc += 10;
          kin += 10;
          handEye += 10;
          agil += 5;
          enu += 5;
          dri += 5;
          inu += 10;
          comSen += 10;
          ref += 5;
          lp = 15;
          mor -= 25;
          san -= 25;
          cho += 25;
          mel += 25;
          phe -= 25;
          int[] array = {250,500,750,1000,1500,2000,2500,3000};
          int size = gen.nextInt(8);
          double variance = gen.nextDouble(0.26,0.41);
          age = array[size] * variance;
          if(gnum < 52){
                hnum = heightGen(6, 4, 33);
            }
          else{
                hnum = heightGen(6, 4, 33);
            }
       }
      else if(rnum == 23){
          race = "Elf, Light";
          phyFit += 5;
          str -= 60;
          bodAtt -= 10;
          heal += 10;
          fac += 10;
          voc += 10;
          kin += 10;
          handEye += 10;
          agil += 5;
          enu += 5;
          dri += 5;
          inu += 10;
          comSen += 10;
          ref += 5;
          lp = 15;
          mor += 15;
          san += 25;
          mel -= 25;
          int[] array = {250,500,750,1000,1500,2000,2500,3000};
          int size = gen.nextInt(8);
          double variance = gen.nextDouble(0.15);
          age = array[size] * variance;
          if(gnum < 52){
                hnum = heightGen(6, 4, 33);
            }
          else{
                hnum = heightGen(6, 4, 33);
            }
      }
      else if(rnum < 54){
          race = "Human";
          age = ageGen(4, 100, 4, 30);
          if(gnum < 52){
                hnum = heightGen(6, 6, 49);
            }
          else{
                hnum = heightGen(8, 4, 44);
            }
      }
      else if(rnum < 74){
          race = "Kobold";
          str -= 40;
          bodAtt -= 15;
          fac -= 15;
          voc -= 15;
          kin += 15;
          rhe -= 10;
          handEye += 15;
          agil += 15;
          reaSpd += 15;
          enu += 15;
          lan -= 10;
          ana -= 10;
          spa += 15;
          dri -= 15;
          lp = 15;
          mor -= 50;
          san -= 25;
          cho += 25;
          phe += 25;
          age = ageGen(4, 100, 5, 25);
          if(gnum < 52){
                hnum = heightGen(6, 6, 33);
            }
          else{
                hnum = heightGen(6, 4, 36);
            }
      }
    else if(rnum < 80){
          race = "Ogre";
          phyFit -= 18;
          str += 240;
          bodAtt -= 20;
          fac -= 20;
          kin -= 40;
          rhe -= 15;
          handEye -= 40;
          agil -= 30;
          reaSpd -= 25;
          enu -= 50;
          lan -= 50;
          math -= 50;
          ana -= 50;
          spa -= 10;
          dri -= 15;
          inu -= 20;
          comSen -= 30;
          ca = 13;
          lp = 30;
          eth -= 50;
          mor -= 50;
          san -= 25;
          cho += 25;
          phe += 25;
          age = ageGen(4, 100, 2, 55);
          if(gnum < 52){
                hnum = heightGen(6, 8, 81);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      else if(rnum < 82){
          race = "Ogre, Cliff";
          str += 200;
          bodAtt -= 20;
          fac -= 20;
          kin -= 20;
          rhe -= 15;
          handEye -= 10;
          agil -= 15;
          reaSpd -= 25;
          enu -= 50;
          lan -= 50;
          math -= 10;
          ana -= 25;
          dri -= 15;
          inu -= 20;
          comSen -= 30;
          ca = 13;
          lp = 27;
          eth -= 50;
          mor -= 50;
          san -= 25;
          cho += 25;
          mel += 25;
          phe -= 25;
          age = ageGen(4, 100, 2, 55);
          if(gnum < 52){
                hnum = heightGen(6, 8, 81);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      else if(rnum < 85){
          race = "Ogre, Gruagach";
          phyFit -= 22;
          str += 275;
          bodAtt -= 30;
          heal -= 5;
          fac -= 35;
          kin -= 75;
          rhe -= 30;
          handEye -= 40;
          agil -= 45;
          reaSpd -= 35;
          enu -= 50;
          lan -= 60;
          math -= 60;
          ana -= 60;
          spa -= 15;
          dri -= 30;
          inu -= 20;
          comSen -= 60;
          ca = 13;
          lp = 35;
          eth -= 50;
          mor -= 50;
          mel -= 25;
          phe += 25;
          age = ageGen(4, 100, 2, 55);
          if(gnum < 52){
                hnum = heightGen(6, 8, 81);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      else if(rnum == 85){
          race = "Ogre, Kinder-fresser";
          str += 240;
          bodAtt -= 10;
          fac -= 12;
          kin -= 20;
          rhe += 15;
          handEye -= 40;
          agil -= 30;
          reaSpd -= 25;
          enu -= 10;
          lan -= 10;
          math -= 50;
          ana -= 50;
          spa -= 10;
          dri -= 15;
          comSen -= 35;
          ca = 13;
          lp = 30;
          eth -= 50;
          mor -= 50;
          san -= 25;
          cho += 25;
          phe += 25;
          age = ageGen(4, 100, 2, 55);
          if(gnum < 52){
                hnum = heightGen(6, 8, 81);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      else if(rnum == 86 || rnum == 87){
          race = "Troll, Borbytingarna";
          phyFit += 20;
          str += 100;
          bodAtt -= 50;
          fac -= 40;
          kin -= 40;
          handEye -= 5;
          agil -= 25;
          reaSpd -= 20;
          lan -= 90;
          math -= 60;
          ana -= 60;
          spa -= 10;
          ca = 14;
          lp = 27;
          eth -= 50;
          mor -= 50;
          san -= 25;
          cho += 25;
         age = ageGen(4, 100, 3, 40);
          if(gnum < 52){
                hnum = heightGen(6, 8, 69);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      else if(rnum < 91){
          race = "Troll, Hill";
          phyFit -= 25;
          str += 100;
          bodAtt -= 70;
          fac -= 40;
          kin -= 40;
          handEye -= 20;
          agil -= 25;
          reaSpd -= 20;
          lan -= 90;
          math -= 60;
          ana -= 60;
          spa -= 10;
          ca = 14;
          lp = 27;
          eth -= 50;
          mor -= 50;
          san -= 25;
          cho += 25;
          age = ageGen(4, 100, 3, 40);
          if(gnum < 52){
                hnum = heightGen(6, 8, 69);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      else{
          race = "Troll, Subterranean";
          phyFit += 5;
          str += 100;
          kin -= 40;
          handEye -= 20;
          agil -= 25;
          reaSpd -= 20;
          lan += 10;
          math += 10;
          ana += 10;
          spa += 10;
          ca = 14;
          lp = 27;
          eth -= 50;
          mor -= 50;
          san -= 25;
          cho += 25;
          age = ageGen(4, 100, 3, 40);
          if(gnum < 52){
                hnum = heightGen(6, 8, 69);
            }
          else{
                hnum = heightGen(8, 6, 68);
            }
      }
      System.out.println("Race: " + race);
      double height = hnum/12;
      
      //gender
      String gender;
      if(gnum > 53){
          gender = "Female";
          san += 2;
          cho -= 2;
          phyFit = phyFit * 0.95;
          str = str * 0.85;
          bodAtt = bodAtt * 1.03;
          fac = fac * 1.03;
          lan = lan * 1.02;
          math = math * 0.97;
          spa = spa * 0.97;
          dri = dri * 0.98;
          inu = inu * 1.05;
          ref = ref * 1.04;
      }
      else if(gnum < 52){
          gender = "Male";
          san -= 2;
          cho += 2;
          phyFit = phyFit * 1.05;
          str = str * 1.15;
          bodAtt = bodAtt * 0.97;
          fac = fac * 0.97;
          lan = lan * 0.98;
          math = math * 1.03;
          spa = spa * 1.03;
          dri = dri * 1.02;
          inu = inu * 0.95;
          ref = ref * 0.96;
          if(rnum > 90){
              bodAtt -= 50;
              fac -= 40;
          }
      }
      else{
          gender = "Intersex";
      }
      System.out.println("Sex: " + gender);
      System.out.println(" ");
      System.out.println("ABILITIES");
      System.out.println("Physique: " + phy + ", Physical Fitness: " + (int) phyFit + ", Strength: " + (int) str + ", Bodily Attractiveness: " + (int) bodAtt + ", Health: " + (int) heal);
      System.out.println("Charisma: " + cha + ", Facial: " + (int) fac + ", Vocial: " + (int) voc + ", Kinetic: " + (int) kin + ", Rhetorical: " + (int) rhe);
      System.out.println("Dexterity: " + dex + ", Hand-Eye Coordination: " + (int) handEye + ", Agility: " + (int) agil + ", Reaction Speed: " + (int) reaSpd + ", Enunication: " + (int) enu);
      System.out.println("Intelligence: " + intel + ", Language: " + (int) lan + ", Math: " + (int) math + ", Analytical: " + (int) ana + ", Spatial: " + (int) spa);
      System.out.println("Wisdom: " + wis + ", Drive: " + (int) dri + ", Intuition: " + (int) inu + ", Common Sense: " + (int) comSen + ", Reflection: " + (int) ref);
      System.out.println("BODY");
      System.out.println("Age: " + (int)age + " years");
      System.out.println("Height: " + height + " ft");
  }
}