import java.util.Arrays;
import java.util.Random;


class day {
    public static void main(String[] args) {
         {
            int[] s = new int[9];               //номер 1
            for (int i = 0; i < s.length ; i++) {
                s[i] = 2*i+1;    }               
            


            float[] x  =  new float[13];            //2
            Random random  = new Random();
            for (int i = 0; i< x.length; i++){
                x[i] = -3.0f + 5.0f * random.nextFloat();
            }

            
            double [][] w =  new double[9][13];                //3
            for ( int i = 0; i < 9;i++){
                if (s[i] == 11){
                for ( int j=0; j <13;j++){
                    double arctan  = Math.atan(1.0/Math.pow(Math.E,Math.abs(j)));
                    double stepen1  = 0.25/(1.0-Math.pow(j,1.0/3.0));
                    double stepen2 =  Math.pow(j,0.25)*(4+j);
                    double stepenvse =  Math.pow(stepen1,stepen2);
                    double vse = Math.pow(((1.0/3.0+arctan)/0.25),stepenvse);
                    vse = Math.round(vse* 1000.0) / 1000.0;
                    w[i][j] = vse;
                    
                }
                }

                 else if (s[i]== 1 || s[i]== 7 || s[i]== 9 ||s[i]== 13){
                for( int j=0; j <13;j++){
                    double x1 = Math.pow((Math.abs(j)/2.0),2.0);
                    double ln1 = (x1 > 0 && x1 != 1) ? Math.log(x1) : 0; // lOg != 0
                    double vse2 = Math.sin(ln1);
                    vse2 = Math.round(vse2 * 1000.0) / 1000.0;
                    w[i][j] = vse2;
                    
                    


                    
                }
                }

                else if (s[i]== 3 || s[i]== 5 || s[i]== 15 ||s[i]== 17){
                     for( int j=0; j <13;j++){
                        double pdc = Math.pow(j/(0.25+j),j);
                        double vdc_cos = Math.cos(pdc);
                        double tdc_stepen = 2/(Math.log(Math.abs(j))-1);
                        double vse3  = Math.asin(Math.sin(Math.pow(vdc_cos,tdc_stepen)));
                        vse3 = Math.round(vse3 * 1000.0) / 1000.0;
                        w[i][j] = vse3;
                        

                     }
                }
            }



            
            System.out.println(Arrays.deepToString(w));
        }
    }
}

