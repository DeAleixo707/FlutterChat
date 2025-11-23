  // import 'package:cloud_firestore/cloud_firestore.dart';
  import 'package:flutter/material.dart';

  class ChatScreen extends StatelessWidget {
    const ChatScreen({super.key});

    @override
    Widget build(BuildContext context) {
      return Scaffold(
  appBar:AppBar(
    title: Text('Chat'),
    backgroundColor: Theme.of(context).primaryColor,
  ) ,
        body: ListView.builder(itemBuilder: (context, index) {
          return ListTile(
            title: Text('Chat Item $index'),
            subtitle: Text('This is a chat message.'),
            leading: CircleAvatar(
              child: Text('$index'),
            ),
            
          );
        }),

          // floatingActionButton:   FloatingActionButton(
          //   onPressed: () {
          //   FirebaseFirestore.instance.collection('chats').snapshots().listen((snapshot) {
          //       for (var doc in snapshot.docs) {
          //         print(doc.data());
          //       }
          //     });
          //   },
          //   backgroundColor: Theme.of(context).primaryColor,
          //   child: Icon(Icons.add),
          // ),
      );
    }
  }
  