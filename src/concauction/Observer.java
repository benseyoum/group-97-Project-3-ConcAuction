package concauction;

import java.util.List;

// -------------------------------------------------------------------------
/**
 * Observer interface for BiddingManager
 * 
 * @author Alex Zhao (zalex)
 * @version Nov 12, 2026
 */
public interface Observer
{
    // ----------------------------------------------------------
    /**
     * Update observer
     * 
     * @param highestBid
     * @param auctionItem
     * @param currentWinningUser
     * @param finalStandingLines 
     */
    void update(
        int highestBid,
        Item auctionItem,
        User currentWinningUser,
        List<String> finalStandingLines);
}
