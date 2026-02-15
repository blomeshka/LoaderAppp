package com.loaderapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {
    
    private List<Order> orders;
    private OnOrderClickListener listener;
    private boolean showTakeButton;
    
    public interface OnOrderClickListener {
        void onTakeOrderClick(Order order);
    }
    
    public OrderAdapter(List<Order> orders, boolean showTakeButton, OnOrderClickListener listener) {
        this.orders = orders;
        this.showTakeButton = showTakeButton;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        
        holder.tvAddress.setText(order.getAddress());
        holder.tvDateTime.setText(order.getDateTime());
        holder.tvDescription.setText(order.getDescription());
        holder.tvPrice.setText(order.getPricePerHour() + " ₽/час");
        
        if (order.getStatus().equals("taken") && order.getTakenBy() != null) {
            holder.tvTakenBy.setVisibility(View.VISIBLE);
            holder.tvTakenBy.setText("Взял: " + order.getTakenBy());
        } else {
            holder.tvTakenBy.setVisibility(View.GONE);
        }
        
        if (showTakeButton && order.getStatus().equals("available")) {
            holder.btnTakeOrder.setVisibility(View.VISIBLE);
            holder.btnTakeOrder.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTakeOrderClick(order);
                }
            });
        } else {
            holder.btnTakeOrder.setVisibility(View.GONE);
        }
    }
    
    @Override
    public int getItemCount() {
        return orders.size();
    }
    
    public void updateOrders(List<Order> newOrders) {
        this.orders = newOrders;
        notifyDataSetChanged();
    }
    
    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvAddress, tvDateTime, tvDescription, tvPrice, tvTakenBy;
        MaterialButton btnTakeOrder;
        
        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAddress = itemView.findViewById(R.id.tvAddress);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvTakenBy = itemView.findViewById(R.id.tvTakenBy);
            btnTakeOrder = itemView.findViewById(R.id.btnTakeOrder);
        }
    }
}
