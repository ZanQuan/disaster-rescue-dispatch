package com.rescuedispatch.websocket;

import com.rescuedispatch.dto.LocationMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

/**
 * Nhận tọa độ GPS từ Android (/app/team/location) và phát lại cho Web (/topic/locations).
 * TODO: lấy teamId từ JWT thay vì tin dữ liệu client gửi; lưu rescue_teams và team_location_logs.
 */
@Controller
public class LocationSocketController {

    @MessageMapping("/team/location")
    @SendTo("/topic/locations")
    public LocationMessage broadcast(LocationMessage message) {
        return message;
    }
}
