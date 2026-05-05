package com.ubtechinc.cadebot_demo.nav;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.umap.data.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UmapPointAdapter extends RecyclerView.Adapter<DestinationViewHolder> {
    private static final List<Point> EMPTY = new ArrayList();
    public static final String TAG = "DestinationAdapter";
    private LayoutInflater layoutInflater;
    private List<Point> mDestinations = EMPTY;
    private int mSelectedIndex = -1;
    private OnPointClickListener onPointClickListener = null;

    public UmapPointAdapter(Context context) {
        this.layoutInflater = LayoutInflater.from(context);
    }

    public void setDestinations(List<Point> destinations) {
        this.mDestinations = destinations == null ? EMPTY : destinations;
        this.mSelectedIndex = -1;
        notifyDataSetChanged();
    }

    public void setOnPointClickListener(OnPointClickListener onPointClickListener) {
        this.onPointClickListener = onPointClickListener;
    }

    public Point getSelectPoint() {
        int i = this.mSelectedIndex;
        if (i == -1) {
            return null;
        }
        return this.mDestinations.get(i);
    }

    public void clear() {
        this.mSelectedIndex = -1;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DestinationViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = this.layoutInflater.inflate(R.layout.destination_item, parent, false);
        DestinationViewHolder holder = new DestinationViewHolder(view);
        return holder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(DestinationViewHolder holder, int position) {
        holder.bindData(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDestinations.size();
    }

    class DestinationViewHolder extends RecyclerView.ViewHolder {
        private TextView mBoxView;
        private View viewContainer;

        public DestinationViewHolder(View itemView) {
            super(itemView);
            this.viewContainer = itemView;
            this.mBoxView = (TextView) itemView.findViewById(R.id.destination_id);
        }

        public void bindData(int position) {
            this.itemView.setTag(Integer.valueOf(position));
            final Point room = (Point) UmapPointAdapter.this.mDestinations.get(position);
            this.mBoxView.setText(room.getName());
            this.viewContainer.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.UmapPointAdapter$DestinationViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m105x197ce80c(room, view);
                }
            });
            setSelectedState(position);
        }

        /* JADX INFO: renamed from: lambda$bindData$0$com-ubtechinc-cadebot_demo-nav-UmapPointAdapter$DestinationViewHolder, reason: not valid java name */
        /* synthetic */ void m105x197ce80c(Point room, View v) {
            int clickIndex = ((Integer) this.viewContainer.getTag()).intValue();
            if (UmapPointAdapter.this.mSelectedIndex == clickIndex) {
                UmapPointAdapter.this.mSelectedIndex = -1;
                if (UmapPointAdapter.this.onPointClickListener != null) {
                    UmapPointAdapter.this.onPointClickListener.onPointClick(null);
                }
            } else {
                UmapPointAdapter.this.mSelectedIndex = clickIndex;
                if (UmapPointAdapter.this.onPointClickListener != null) {
                    UmapPointAdapter.this.onPointClickListener.onPointClick(room);
                }
            }
            UmapPointAdapter.this.notifyDataSetChanged();
        }

        private void setSelectedState(int position) {
            if (position == UmapPointAdapter.this.mSelectedIndex) {
                boxSelected();
            } else {
                clearBoxSelected();
            }
        }

        private void boxSelected() {
            this.viewContainer.setBackgroundResource(R.mipmap.item_press_blue);
            this.mBoxView.setTextColor(Color.parseColor("#FFFFFF"));
        }

        private void clearBoxSelected() {
            this.viewContainer.setBackgroundResource(R.mipmap.item_bg);
            this.mBoxView.setTextColor(Color.parseColor("#535665"));
        }
    }
}
