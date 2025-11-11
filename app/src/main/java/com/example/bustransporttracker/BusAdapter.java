package com.example.bustransporttracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BusAdapter extends RecyclerView.Adapter<BusAdapter.BusViewHolder> {

    private List<Bus> busList;
    private OnBusClickListener listener;

    public interface OnBusClickListener {
        void onBuyTicketClick(Bus bus);
    }

    public BusAdapter(List<Bus> busList, OnBusClickListener listener) {
        this.busList = busList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BusViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bus, parent, false);
        return new BusViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BusViewHolder holder, int position) {
        Bus bus = busList.get(position);
        holder.bind(bus);
    }

    @Override
    public int getItemCount() {
        return busList.size();
    }

    class BusViewHolder extends RecyclerView.ViewHolder {
        TextView tvBusNumber, tvRoute, tvFare, tvETA;
        Button btnBuyTicket;

        public BusViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBusNumber = itemView.findViewById(R.id.tvBusNumber);
            tvRoute = itemView.findViewById(R.id.tvRoute);
            tvFare = itemView.findViewById(R.id.tvFare);
            tvETA = itemView.findViewById(R.id.tvETA);
            btnBuyTicket = itemView.findViewById(R.id.btnBuyTicket);
        }

        public void bind(Bus bus) {
            tvBusNumber.setText("Bus #" + bus.getBusNumber());
            tvRoute.setText(bus.getRoute());
            tvFare.setText("₹" + bus.getFare());
            tvETA.setText("ETA: " + bus.getEta());

            btnBuyTicket.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onBuyTicketClick(bus);
                }
            });
        }
    }
}