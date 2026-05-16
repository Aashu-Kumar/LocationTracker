package com.aashu.locationtracker.ui.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aashu.locationtracker.R
import com.aashu.locationtracker.data.model.TrackingSession
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.location.Location

class HistoryAdapter(
    private val sessions: List<TrackingSession>,
    private val distances: Map<Long, Float>,
    private val onClick: (TrackingSession) -> Unit
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val tvDate: TextView =
            view.findViewById(R.id.tvDate)

        val tvStartTime: TextView =
            view.findViewById(R.id.tvStartTime)

        val tvEndTime: TextView =
            view.findViewById(R.id.tvEndTime)

        val tvDistance: TextView =
            view.findViewById(R.id.tvDistance)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_tracking_session,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {

        return sessions.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val session = sessions[position]

        val sdf =
            SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
            )

        holder.tvDate.text =
            "Date: ${sdf.format(Date(session.startTime))}"

        holder.tvStartTime.text =
            "Start: ${sdf.format(Date(session.startTime))}"

        holder.tvEndTime.text =
            "End: ${
                if (session.endTime != 0L)
                    sdf.format(Date(session.endTime))
                else
                    "Tracking..."
            }"


        val durationMillis =
            session.endTime - session.startTime


        val distance =
            distances[session.sessionId] ?: 0f

        holder.tvDistance.text =
            if (distance > 1000)
                "Distance: %.2f km".format(distance / 1000)
            else
                "Distance: %.2f m".format(distance)


        val minutes =
            durationMillis / 1000 / 60

        holder.tvEndTime.append(
            "\nDuration: $minutes minutes"
        )

        holder.itemView.setOnClickListener {

            onClick(session)
        }
    }
}