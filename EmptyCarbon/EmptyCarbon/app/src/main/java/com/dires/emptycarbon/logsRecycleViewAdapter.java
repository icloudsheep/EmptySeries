package com.dires.emptycarbon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

class logsRecyclerViewAdapter extends RecyclerView.Adapter<logsRecyclerViewAdapter.logsRecyclerViewHolder> {

    private final ArrayList<beanItem> datas;

    public logsRecyclerViewAdapter(ArrayList<beanItem> inputDatas) {
        datas = new ArrayList<>();
        datas.addAll(inputDatas);
    }

    @NonNull
    @Override
    public logsRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View logsDisplay = inflater.inflate(R.layout.logs_display, parent, false);
        return new logsRecyclerViewHolder(logsDisplay, parent);
    }

    @Override
    public void onBindViewHolder(@NonNull logsRecyclerViewHolder holder, int position) {
        holder.setData(position + 1, datas.get(position));
    }

    @Override
    public int getItemCount() {
        if (datas != null) {
            return datas.size();
        }
        else {
            return 0;
        }
    }

    public static class logsRecyclerViewHolder extends RecyclerView.ViewHolder {

        ViewGroup parent;
        TextView logsTopic;
        TextView logsProgramme;
        TextView logsNumber;
        TextView logsCarbon;
        TextView logsItem;
        TextView logsTime;
        ImageView logsDelete;

        public logsRecyclerViewHolder(@NonNull View itemView, ViewGroup parent) {
            super(itemView);

            this.parent = parent;
            logsTopic = itemView.findViewById(R.id.logs_display_topic);
            logsProgramme = itemView.findViewById(R.id.logs_display_programme);
            logsNumber = itemView.findViewById(R.id.logs_display_number);
            logsCarbon = itemView.findViewById(R.id.logs_display_carbon);
            logsItem = itemView.findViewById(R.id.logs_display_item);
            logsTime = itemView.findViewById(R.id.logs_display_time);
            logsDelete = itemView.findViewById(R.id.logs_display_delete);
        }

        public void setData(int indexPlusOne, beanItem beanItem) {
            logsTopic.setText("NO." + indexPlusOne);
            logsProgramme.setText(beanItem.programme);
            logsNumber.setText(beanItem.number);
            logsCarbon.setText(beanItem.carbon);
            logsItem.setText(beanItem.item);
            logsTime.setText(beanItem.time);
            logsDelete.setOnClickListener(view -> {
                Animation viewAppearAnimation =
                        AnimationUtils.loadAnimation(parent.getContext(), R.anim.control_scale);
                viewAppearAnimation.setDuration(200);
                logsDelete.startAnimation(viewAppearAnimation);
                DatabaseOperater databaseOperater = new DatabaseOperater(parent.getContext());
                databaseOperater.delete(BaseActivity.databaseItem.time, 0, beanItem.time);

                BaseActivity.isLogsDisplayRefresh = true;
                BaseActivity.isSearchLogsDisplayRefresh = true;
            });
        }
    }
}

