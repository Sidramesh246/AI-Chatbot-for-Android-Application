package com.example.ceasorchatbot;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class ChatRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>
{private ArrayList<ChatsModal> chatsModalArrayList;
 private Context context;
 private static final int VIEW_TYPE_USER = 0;
 private static final int VIEW_TYPE_BOT = 1;
 public ChatRVAdapter(ArrayList<ChatsModal> chatsModalArrayList, Context context)
{
 this.chatsModalArrayList = chatsModalArrayList;
 this.context = context;
 }
 @NonNull
 @Override
 public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
int viewType) {
 LayoutInflater inflater = LayoutInflater.from(parent.getContext());
 View view;
 switch (viewType) {
 case VIEW_TYPE_USER:
 view = inflater.inflate(R.layout.user_msg_rv_item, parent, false);
 return new UserViewHolder(view);
 case VIEW_TYPE_BOT:
 view = inflater.inflate(R.layout.bot_msg_rv_item, parent, false);
 return new BotViewHolder(view);
 default:
 return null;
 }
 }
 @Override
 public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int
position) {
 ChatsModal chatsModal = chatsModalArrayList.get(position);
 switch (holder.getItemViewType()) {
 case VIEW_TYPE_USER:
 ((UserViewHolder) holder).userTV.setText(chatsModal.getMessage());
 break
 case VIEW_TYPE_BOT:
 ((BotViewHolder) holder).botMsgTV.setText(chatsModal.getMessage());
 break;
 }
 }
 @Override
 public int getItemCount() {
 return chatsModalArrayList.size();
 }
 @Override
 public int getItemViewType(int position) {
 String sender = chatsModalArrayList.get(position).getSender();
 return sender.equals(MainActivity.USER_KEY) ? VIEW_TYPE_USER :
VIEW_TYPE_BOT;
 }
 public static class UserViewHolder extends RecyclerView.ViewHolder {
 TextView userTV;
 public UserViewHolder(@NonNull View itemView) {
 super(itemView);
 userTV = itemView.findViewById(R.id.idTVUser);
 }
 }
 public static class BotViewHolder extends RecyclerView.ViewHolder {
 TextView botMsgTV;
 public BotViewHolder(@NonNull View itemView) {
 super(itemView);
 botMsgTV = itemView.findViewById(R.id.idTVBot);
 }
 }
}