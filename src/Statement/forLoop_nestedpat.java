package Statement;

// Print the following pattern using for loop
//  *
//	*	*
//	*	*	*
//	*	*	*	*
//	*	*	*	*	*
//	*	*	*	*	*	*
//	*	*	*	*	*	*	*
//	*	*	*	*	*	*	*	*

//public class forLoop_nestedpat {
//    public static void main(String[] args) {
//        for (int x=1; x<=8; x++)
//        {
//            for (int y=1; y<=x; y++)
//            {
//                System.out.print("\t*");
//            }
//            System.out.println( );
//        }
//    }
//}




public class forLoop_nestedpat {
    public static void main(String[] args) {
        for (int x=8; x>=1; x--)
        {
            for (int y=1; y<=x; y++)   // for(int y=1;y<=x;y++)
            {
                System.out.print(" \t *" +x);
               // System.out.print(" \t *" );
            }
            System.out.println( );
        }
    }
}

//         * 	 * 	 * 	 * 	 * 	 * 	 * 	 *
//         * 	 * 	 * 	 * 	 * 	 * 	 *
//         * 	 * 	 * 	 * 	 * 	 *
//         * 	 * 	 * 	 * 	 *
//         * 	 * 	 * 	 *
//         * 	 * 	 *
//         * 	 *
//         *
