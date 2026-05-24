package com.example.ordersapplication;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<OrderModel> orderList;

    public OrderAdapter(Context context, List<OrderModel> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @Override
    public OrderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);

        holder.productName.setText(order.getProductName());
        holder.orderId.setText("Order ID: " + order.getOrderId());
        holder.productPrice.setText(order.getPrice());
        holder.productImage.setImageResource(order.getImageRes());

        String status = order.getStatus();
        holder.orderStatus.setText(status);

        switch (status) {
            case "Delivered":
                holder.orderStatus.setBackgroundResource(R.drawable.status_delivered_bg);
                break;
            case "Processing":
                holder.orderStatus.setBackgroundResource(R.drawable.status_processing_bg);
                break;
            case "Cancelled":
                holder.orderStatus.setBackgroundResource(R.drawable.status_cancelled_bg);
                break;
        }

        holder.trackOrderBtn.setOnClickListener(v -> {
        });

        holder.viewDetails.setOnClickListener(v -> {
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName, orderId, productPrice, orderStatus, viewDetails;
        Button trackOrderBtn;
        CardView cardView;

        public OrderViewHolder(View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.productImage);
            productName = itemView.findViewById(R.id.productName);
            orderId = itemView.findViewById(R.id.orderId);
            productPrice = itemView.findViewById(R.id.productPrice);
            orderStatus = itemView.findViewById(R.id.orderStatus);
            trackOrderBtn = itemView.findViewById(R.id.trackOrderBtn);
            viewDetails = itemView.findViewById(R.id.viewDetails);
            cardView = (CardView) itemView;
        }
    }
}
