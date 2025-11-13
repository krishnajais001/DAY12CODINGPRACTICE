#include <iostream>
#include <list>
using namespace std;

int main(){
list<int>Mylist;
Mylist.push_front(10);
Mylist.push_front(20);
Mylist.push_front(30);
Mylist.push_back(100);
Mylist.push_back(200);
Mylist.push_back(300);

list <int> :: iterator it=Mylist.begin();
while (it!=Mylist.end())
{
    cout<<*it<<" ";
    it++;
}
cout<<endl;

cout<<Mylist.front()<<endl;
cout<<Mylist.back()<<endl;



    return 0;
}