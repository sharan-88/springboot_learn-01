package com.example.simpleapp;

public interface Computer {

    String  compile();
}


//   we know that spring refer type of vaiable to create a object here we are refering interface where 2 class implements the interface
//    Description:
//
//    Field d1 in com.example.simpleapp.Alien required a single bean, but 2 were found:
//            - deskstop: defined in file [C:\Users\Sharana Basava\Downloads\simpleapp\simpleapp\target\classes\com\example\simpleapp\Deskstop.class]
//            - mobile: defined in file [C:\Users\Sharana Basava\Downloads\simpleapp\simpleapp\target\classes\com\example\simpleapp\Mobile.class]
//      so we make use of primary or qualifier
//       primary is used on classes says this to refer primary
//     qualifer = internally spring creates a object with name = lowercase(className ) so we mention that in qualifier
//    if mention 2/ more then same exception

