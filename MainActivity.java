package com.example.ceasorchatbot;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public class MainActivity extends AppCompatActivity {
 private RecyclerView chatsRV;
 private EditText userMsgEdt;
 private FloatingActionButton sendMsgFAB;
 private final String BOT_KEY = "bot";
 public static final String USER_KEY = "user";
 private ArrayList<ChatsModal> chatsModalArrayList;
 private ChatRVAdapter chatRVAdapter;
 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);
 chatsRV = findViewById(R.id.idRVChats);
 userMsgEdt = findViewById(R.id.idEdtMessage);
 sendMsgFAB = findViewById(R.id.idFABSend);
 chatsModalArrayList = new ArrayList<>();
 chatRVAdapter = new ChatRVAdapter(chatsModalArrayList, this);
 LinearLayoutManager manager = new LinearLayoutManager(this);
 chatsRV.setLayoutManager(manager);
 chatsRV.setAdapter(chatRVAdapter);
 sendMsgFAB.setOnClickListener(new View.OnClickListener() {
 @Override
 public void onClick(View v) {
 sendMessage();
 }
 });
 // Enable send button on keyboard action
 userMsgEdt.setOnEditorActionListener(new EditText.OnEditorActionListener() {
 @Override
 public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
 if (actionId == EditorInfo.IME_ACTION_SEND) {
 sendMessage();
 return true;
 }
 return false;
 }
 });
 }
 private void sendMessage() {
 String message = userMsgEdt.getText().toString().trim();
 if (message.isEmpty())
 Toast.makeText(MainActivity.this, "Please enter your query",
Toast.LENGTH_SHORT).show();
 return;
 }
 addMessage(message, USER_KEY);
 getResponse(message);
 userMsgEdt.setText("");
 }
 private void getResponse(String message) {
 // Construct the URL with the message and API key
 String baseUrl = "http://api.brainshop.ai/";
 String bid = "180600";
 String apiKey = "2wMeSPg5sh3thw4x";
 String uid = "testUser"; // You may need to replace this with an actual user identifier
 String url = String.format("%sget?bid=%s&key=%s&uid=%s&msg=%s", baseUrl,
bid, apiKey, uid, message);
 Retrofit retrofit = new Retrofit.Builder()
 .baseUrl(baseUrl)
 .addConverterFactory(GsonConverterFactory.create())
 .build();
 RetrofitAPI retrofitAPI = retrofit.create(RetrofitAPI.class);
 Call<MsgModal> call = retrofitAPI.getMessage(url);
 call.enqueue(new Callback<MsgModal>() {
 @Override
 public void onResponse(Call<MsgModal> call, Response<MsgModal> response)
{
 if (response.isSuccessful() && response.body() != null) {
 MsgModal modal = response.body();
 String botResponse = modal.getCnt();
 addMessage(botResponse, BOT_KEY);
 } else {
 // Log error if the response is not successful
 Log.e("API Error", "Failed to get response from bot API");
 }
 }
 @Override
 public void onFailure(Call<MsgModal> call, Throwable t) {
 // Log error if the API call fails
 Log.e("API Error", "Failed to communicate with the bot API", t);
 }
 });
 }
 private void addMessage(String message, String sender) {
 chatsModalArrayList.add(new ChatsModal(message, sender));
 chatRVAdapter.notifyItemInserted(chatsModalArrayList.size() - 1);
 scrollToBottom();
 }
 private void scrollToBottom() {
 chatsRV.scrollToPosition(chatsModalArrayList.size() - 1);
 }
}

