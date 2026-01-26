package sokolov.spring.eventnotificator.notification.db;


import jakarta.persistence.*;
import sokolov.spring.eventnotificator.notification.domain.EventStatus;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class NotificationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id")
    private Long eventId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "changedUserId")
    private Long changedUserId;
    @Column(name = "owner_id")
    private Long ownerId;

    @Column(name = "old_name")
    private String oldName;
    @Column(name = "new_name")
    private String newName;

    @Column(name = "old_max_places")
    private Integer oldMaxPlaces;

    @Column(name = "new_max_places")
    private Integer newMaxPlaces;
    @Column(name = "old_date")
    private LocalDateTime oldDate;
    @Column(name = "new_date")
    private LocalDateTime newDate;
    @Column(name = "old_cost")
    private Integer oldCost;
    @Column(name = "new_cost")
    private Integer newCost;
    @Column(name = "old_duration")
    private Integer oldDuration;
    @Column(name = "new_duration")
    private Integer newDuration;
    @Column(name = "old_location_id")
    private Long oldLocationId;
    @Column(name = "new_location_id")
    private Long newLocationId;
    @Column(name = "old_status")
    private EventStatus oldStatus;
    @Column(name = "newStatus")
    private EventStatus newStatus;
    @Column(name = "created")
    private LocalDateTime createdAt;

    @Column(name = "is_read")
    private Boolean isRead = false;


    public NotificationEntity() {
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getChangedUserId() {
        return changedUserId;
    }

    public void setChangedUserId(Long changedUserId) {
        this.changedUserId = changedUserId;
    }

    public String getOldName() {
        return oldName;
    }

    public void setOldName(String oldName) {
        this.oldName = oldName;
    }

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public Integer getOldMaxPlaces() {
        return oldMaxPlaces;
    }

    public void setOldMaxPlaces(Integer oldMaxPlaces) {
        this.oldMaxPlaces = oldMaxPlaces;
    }

    public Integer getNewMaxPlaces() {
        return newMaxPlaces;
    }

    public void setNewMaxPlaces(Integer newMaxPlaces) {
        this.newMaxPlaces = newMaxPlaces;
    }

    public LocalDateTime getOldDate() {
        return oldDate;
    }

    public void setOldDate(LocalDateTime oldDate) {
        this.oldDate = oldDate;
    }

    public LocalDateTime getNewDate() {
        return newDate;
    }

    public void setNewDate(LocalDateTime newDate) {
        this.newDate = newDate;
    }

    public Integer getOldCost() {
        return oldCost;
    }

    public void setOldCost(Integer oldCost) {
        this.oldCost = oldCost;
    }

    public Integer getNewCost() {
        return newCost;
    }

    public void setNewCost(Integer newCost) {
        this.newCost = newCost;
    }

    public Integer getOldDuration() {
        return oldDuration;
    }

    public void setOldDuration(Integer oldDuration) {
        this.oldDuration = oldDuration;
    }

    public Integer getNewDuration() {
        return newDuration;
    }

    public void setNewDuration(Integer newDuration) {
        this.newDuration = newDuration;
    }

    public Long getOldLocationId() {
        return oldLocationId;
    }

    public void setOldLocationId(Long oldLocationId) {
        this.oldLocationId = oldLocationId;
    }

    public Long getNewLocationId() {
        return newLocationId;
    }

    public void setNewLocationId(Long newLocationId) {
        this.newLocationId = newLocationId;
    }

    public EventStatus getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(EventStatus oldStatus) {
        this.oldStatus = oldStatus;
    }

    public EventStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(EventStatus status) {
        this.newStatus = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getRead() {
        return isRead;
    }

    public void setRead(Boolean read) {
        isRead = read;
    }
}
