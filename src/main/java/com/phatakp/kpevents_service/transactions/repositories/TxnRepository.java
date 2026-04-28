package com.phatakp.kpevents_service.transactions.repositories;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.dtos.CommitteeBalanceDTO;
import com.phatakp.kpevents_service.transactions.dtos.DonationStatDTO;
import com.phatakp.kpevents_service.transactions.dtos.UserBalanceDTO;
import com.phatakp.kpevents_service.transactions.models.Txn;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TxnRepository extends JpaRepository<Txn, String> {
    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation d " +
            "where t.committee=:committee " +
            "and t.txnType='DONATION' " +
            "and t.year=:year " +
            "and (t.txnSubType is null " +
            "or t.txnSubType in ('ADDITIONAL','EXTERNAL')) " +
            "order by d.building, d.flat ")
    List<Txn> getDonations(
            @Param("committee") Committee committee,
            @Param("year") Short year);


    @Query(value = "select t from Txn t " +
            "where t.trfId=:trfId " +
            "and t.id <> :txnId " +
            "and t.trfId is not null")
    Txn getSecondLegOfTransfer(
            @Param("trfId") String trfId,
            @Param("txnId") String txnId);


    @Query(value = "select t.committee as committee, " +
            "t.year as year, d.building as building, " +
            "coalesce(sum(t.amount),0) as amount " +
            "from transactions t " +
            "join donations d on t.id = d.txn_id " +
            "where t.txn_type='DONATION' " +
            "and t.txn_sub_type is null " +
            "group by t.committee, t.year, d.building ", nativeQuery = true)
    List<DonationStatDTO> getDonationStatsGroupByBuilding();


    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation " +
            "where t.committee= :committee " +
            "and t.txnType= :txnType " +
            "and t.year= :year " +
            "order by t.trfId, t.date desc")
    List<Txn> getExpenseOrTransfers(
            @Param("committee") Committee committee,
            @Param("txnType") TxnType txnType,
            @Param("year") Short year);


    @Query(value = "select committee, year, txn_type, txn_sub_type," +
            "coalesce(sum(amount),0) amount " +
            "from transactions " +
            "where txn_type <> 'TRANSFER' " +
            "group by committee, year, txn_type, txn_sub_type", nativeQuery = true)
    List<CommitteeBalanceDTO> getCommitteeBalances();


    @Query(value = "select t.txn_user_id, u.first_name, u.last_name, u.image_url," +
            "u.building||u.flat flat_number, t.committee, " +
            "t.txn_type, t.txn_sub_type, " +
            "coalesce(sum(t.amount),0) amount " +
            "from transactions t " +
            "join users u " +
            "on t.txn_user_id=u.clerk_id " +
            "group by t.txn_user_id, u.first_name, u.last_name, u.building, u.flat, u.image_url," +
            "t.committee, t.txn_type, t.txn_sub_type ", nativeQuery = true)
    List<UserBalanceDTO> getUserBalances();

    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation " +
            "left join fetch t.annadaanBookings " +
            "where t.txnType='DONATION' " +
            "and t.committee='CULTURAL' " +
            "and t.txnSubType = 'ANNADAAN' " +
            "and t.year=:year ")
    List<Txn> getAnnadaanBookings(
            @Param("year") Short year);


    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation " +
            "left join fetch t.annadaanBookings " +
            "where t.id=:txnId ")
    Optional<Txn> findById(
            @Param("txnId") String txnId);

    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation " +
            "left join fetch t.annadaanBookings " +
            "where t.id=:txnId ")
    Optional<Txn> findAnnadaanTxnById(
            @Param("txnId") String txnId);

    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation " +
            "left join fetch t.templeBookings " +
            "where t.id=:txnId ")
    Optional<Txn> findTempleTxnById(
            @Param("txnId") String txnId);


    @Query("select t from Txn t " +
            "left join fetch t.txnUser " +
            "left join fetch t.logUser " +
            "left join fetch t.donation " +
            "left join fetch t.templeBookings " +
            "where t.txnType='DONATION' " +
            "and t.committee='TEMPLE' " +
            "and t.txnSubType='ITEMIZED' ")
    List<Txn> getTempleBookings();
}
