#include<iostream>
#include<cctype>
int main(){
    char cons;
    std::cin >> cons;
    cons = tolower(cons);
    if(cons != 'a' && cons != 'e' && cons != 'i' && cons != 'o' && cons != 'u' ){
        std::cout << "SIM"<<std::endl;
    }
    else{
    }
    return 0;
}