package br.uniceub.ads.pdm.app_copa2026.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import br.uniceub.ads.pdm.app_copa2026.R;

public class StadiumPagerAdapter extends RecyclerView.Adapter<StadiumPagerAdapter.StadiumViewHolder> {

    private final List<JSONObject> stadiumList;

    public StadiumPagerAdapter(List<JSONObject> stadiumList) {
        this.stadiumList = stadiumList;
    }

    @NonNull
    @Override
    public StadiumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_detalhe_estadio, parent, false);
        return new StadiumViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StadiumViewHolder holder, int position) {
        JSONObject stadium = stadiumList.get(position);
        Context context = holder.itemView.getContext();

        try {
            holder.txtNome.setText(stadium.getString("name"));
            holder.txtLocal.setText(stadium.getString("city") + ", " + stadium.getString("country"));
            holder.txtAno.setText(String.valueOf(stadium.getInt("yearOpened")));
            holder.txtEstilo.setText(stadium.getString("architecturalStyle"));

            int cap = stadium.getInt("capacity");
            holder.txtCapacidade.setText(NumberFormat.getNumberInstance(Locale.US).format(cap));

            // Historical Facts (Text Only)
            JSONArray facts = stadium.getJSONArray("historicalFacts");
            StringBuilder factsSb = new StringBuilder();
            for (int i = 0; i < facts.length(); i++) {
                factsSb.append("• ").append(facts.getString(i));
                if (i < facts.length() - 1) factsSb.append("\n\n");
            }
            holder.txtFatos.setText(factsSb.toString());

            // Matches Hosted (Text Only - CLEAN DESIGN)
            JSONArray matches = stadium.getJSONArray("matchesHosted");
            StringBuilder matchesSb = new StringBuilder();
            for (int i = 0; i < matches.length(); i++) {
                JSONObject match = matches.getJSONObject(i);
                String stage = translateStage(context, match.getString("stage"));
                
                matchesSb.append("⚽ ").append(match.getString("teams"))
                         .append("\n   ").append(stage)
                         .append(" - ").append(match.getString("displayDate"));
                if (i < matches.length() - 1) matchesSb.append("\n\n");
            }
            holder.txtPartidas.setText(matchesSb.toString());

            // Map Initialization
            final double lat = stadium.optDouble("lat", 0);
            final double lng = stadium.optDouble("lng", 0);
            final String name = stadium.getString("name");
            final String mapsUrl = stadium.optString("googleMapsUrl", "");

            holder.mapView.onCreate(null);
            holder.mapView.getMapAsync(googleMap -> {
                LatLng pos = new LatLng(lat, lng);
                googleMap.addMarker(new MarkerOptions().position(pos).title(name));
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 13f));
                googleMap.getUiSettings().setMapToolbarEnabled(false);
                googleMap.setOnMapClickListener(latLng -> abrirGoogleMaps(context, mapsUrl));
            });

            // Header Image
            int imageResId = context.getResources().getIdentifier(stadium.getString("id"), "drawable", context.getPackageName());
            if (imageResId != 0) {
                holder.imgHeader.setImageResource(imageResId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirGoogleMaps(Context context, String url) {
        if (url == null || url.isEmpty()) return;
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        intent.setPackage("com.google.android.apps.maps");
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        }
    }

    private String translateStage(Context context, String stage) {
        if (stage == null) return "";
        switch (stage) {
            case "Group Stage": return context.getString(R.string.stage_group);
            case "Round of 32": return context.getString(R.string.stage_r32);
            case "Round of 16": return context.getString(R.string.stage_r16);
            case "Quarterfinal": return context.getString(R.string.stage_qf);
            case "Semifinal": return context.getString(R.string.stage_sf);
            case "Final": return context.getString(R.string.stage_final);
            case "Third Place Match": return context.getString(R.string.stage_third);
            case "Opening Match": return context.getString(R.string.stage_opening);
            default: return stage;
        }
    }

    @Override
    public int getItemCount() {
        return stadiumList.size();
    }

    static class StadiumViewHolder extends RecyclerView.ViewHolder {
        ImageView imgHeader;
        MapView mapView;
        TextView txtNome, txtLocal, txtCapacidade, txtAno, txtEstilo, txtFatos, txtPartidas;

        StadiumViewHolder(View itemView) {
            super(itemView);
            imgHeader = itemView.findViewById(R.id.img_detalhe_estadio_header);
            mapView = itemView.findViewById(R.id.map_stadium_view);
            txtNome = itemView.findViewById(R.id.txt_detalhe_nome_estadio);
            txtLocal = itemView.findViewById(R.id.txt_detalhe_local_estadio);
            txtCapacidade = itemView.findViewById(R.id.txt_detalhe_capacidade_valor);
            txtAno = itemView.findViewById(R.id.txt_detalhe_ano_abertura);
            txtEstilo = itemView.findViewById(R.id.txt_detalhe_estilo_arq);
            txtFatos = itemView.findViewById(R.id.txt_detalhe_fatos_historicos);
            txtPartidas = itemView.findViewById(R.id.txt_detalhe_partidas_recebidas);
        }
    }
}
