package com.ubtechinc.cadebot_demo.map.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.map.data.MapDemoItem;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class MapDemoItemAdapter extends RecyclerView.Adapter<DemoItemVHolder> {
    private List<MapDemoItem> datas;
    private IOnMapDemoItemClickListener listener;

    public interface IOnMapDemoItemClickListener {
        void onItemClick(MapDemoItem mapDemoItem, int i);
    }

    public MapDemoItemAdapter(IOnMapDemoItemClickListener listener) {
        this.listener = listener;
    }

    public List<MapDemoItem> getDatas() {
        return this.datas;
    }

    public void setDatas(List<MapDemoItem> datas) {
        this.datas = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DemoItemVHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_map_demo_item, parent, false);
        return new DemoItemVHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(DemoItemVHolder holder, int position) {
        if (holder != null) {
            holder.bindData(getItemData(position), position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MapDemoItem> list = this.datas;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public MapDemoItem getItemData(int position) {
        if (position < 0 || position >= getItemCount()) {
            return null;
        }
        return this.datas.get(position);
    }

    public class DemoItemVHolder extends RecyclerView.ViewHolder {
        TextView tvItem;

        public DemoItemVHolder(View itemView) {
            super(itemView);
            this.tvItem = (TextView) itemView.findViewById(R.id.tv_map_demo_item);
        }

        public void bindData(final MapDemoItem itemData, final int position) {
            this.tvItem.setText(itemData.getItemName());
            this.tvItem.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.adapter.MapDemoItemAdapter.DemoItemVHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (MapDemoItemAdapter.this.listener != null) {
                        MapDemoItemAdapter.this.listener.onItemClick(itemData, position);
                    }
                }
            });
        }
    }
}
