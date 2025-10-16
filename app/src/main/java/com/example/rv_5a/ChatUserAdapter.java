package com.example.rv_5a;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;

public class ChatUserAdapter extends RecyclerView.Adapter<ChatUserAdapter.ChatViewHolder> {

    ArrayList<ChatUser> chatUsers;
    Context context;

    public ChatUserAdapter(Context context, ArrayList<ChatUser> list)
    {
        chatUsers = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.single_chat_user_item_design, parent, false);
        return new ChatViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatUser user = chatUsers.get(position);
        holder.tvUsername.setText(user.getUsername());
        holder.tvLastMsgTime.setText(user.getTime());
        String msg;
        if(user.getLast_msg().length()>15)
            msg = user.getLast_msg().substring(0, 15)+"...";
        else
            msg = user.getLast_msg();

        holder.tvLastMsg.setText(msg);

        if(user.getImg_url().equals("img1"))
        {
            holder.ivProfilePic.setImageResource(R.drawable.img1);
        }
        else
        {
            holder.ivProfilePic.setImageResource(R.drawable.img2);
        }
        if(user.getUnread_msgs() > 0)
        {
            holder.cvNotifications.setVisibility(VISIBLE);
            holder.tvNotifications.setText(String.valueOf(user.getUnread_msgs()));
        }
        else
        {
            holder.cvNotifications.setVisibility(INVISIBLE);
        }



        holder.ivProfilePic.setOnClickListener((v)->{
            ImageView ivPic = new ImageView(context);

            if(user.getImg_url().equals("img1"))
            {
                ivPic.setImageResource(R.drawable.img1);
            }
            else
            {
                ivPic.setImageResource(R.drawable.img2);
            }

            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) (20*context.getResources().getDisplayMetrics().density), (int) (20*context.getResources().getDisplayMetrics().density));
            ivPic.setLayoutParams(layoutParams);

            ivPic.setScaleType(ImageView.ScaleType.FIT_CENTER);

            AlertDialog builder = new AlertDialog.Builder(context)
                    .setTitle(user.getUsername())
                    .setView(ivPic).create();
            builder.show();
            int width = (int) (100 * context.getResources().getDisplayMetrics().density);
            int height = (int) (100 * context.getResources().getDisplayMetrics().density);
            Objects.requireNonNull(builder.getWindow()).setLayout(width, height);
        });
    }

    @Override
    public int getItemCount() {
        return chatUsers.size();
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder{
        ImageView ivProfilePic;
        TextView tvUsername, tvNotifications, tvLastMsg, tvLastMsgTime;
        CardView cvNotifications;

        LinearLayout hidell1, hidell2;

        public ChatViewHolder(@NonNull View i) {
            super(i);
            ivProfilePic = i.findViewById(R.id.ivProfilePic);
            tvUsername = i.findViewById(R.id.tvUsername);
            tvNotifications = i.findViewById(R.id.tvNotifications);
            tvLastMsg = i.findViewById(R.id.tvLastMsg);
            tvLastMsgTime = i.findViewById(R.id.tvLastMsgTime);
            cvNotifications = i.findViewById(R.id.cvNotification);
            hidell1 = i.findViewById(R.id.hideLL1);
            hidell2 = i.findViewById(R.id.hideLL2);
//            hidell1.setVisibility(GONE);
//            hidell2.setVisibility(GONE);
        }

    }
}
