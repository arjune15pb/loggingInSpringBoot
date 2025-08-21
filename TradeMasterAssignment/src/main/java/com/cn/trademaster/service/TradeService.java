package com.cn.trademaster.service;

import com.cn.trademaster.dto.TradeDto;
import com.cn.trademaster.model.Trade;
import com.cn.trademaster.repository.TradeRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TradeService {

    @Autowired
    private TradeRepo tradeRepo;

    /**

     1. Create a logger object here from LoggerFactory and pass tradeService class
       as parameter for the getLogger() method.

     2. Implement logger in the methods below wherever required.

     **/
    Logger logger= LoggerFactory.getLogger(TradeService.class);

    public void executeTrade(TradeDto tradeDto) {
        Trade trade = new Trade();
        trade.setStockId(tradeDto.getStockId());
        trade.setStockName(tradeDto.getStockName());
        trade.setStockHolderUserName(tradeDto.getStockHolderUserName());
        trade.setQuantity(tradeDto.getQuantity());
        trade.setPrice(tradeDto.getPrice());
        trade.setBuyTrade(tradeDto.isBuyTrade());


        try {
            if(trade.getQuantity()>1500){
                throw new RuntimeException();
            }

        }catch(Exception e){
            logger.error("Quantity cannot exceed 1500");
        }

        if(trade.getQuantity()<1500){
            logger.warn("Please remember  the unique username");
            tradeRepo.save(trade);
            /**
             4. Lastly, provide an "INFO" level log displaying a success message after the trade
             is successfully executed/saved.
             **/
            logger.info("Trade successfully executed/saved");
        }


        }


    public List<Trade> getTradeHistory(String username) {
        List<Trade> tradesByUsername;
        tradesByUsername=tradeRepo.findByStockHolderUserName(username);

        try{
            if(tradesByUsername.size()==0){
                throw new RuntimeException();
            }
        }catch(Exception e){
            logger.error("No trades found");

        }

        logger.info("trades found");
        return tradesByUsername;



        /**

         1. Use the findByStockHolderUserName() method of TradeRepo for fetching
            the list of Trade by username and save the returned value from this method
            to the tradesByUsername object declared above.

         2. Implement an "ERROR" level log if no trades are found by the username.

         3. Provide a simple "INFO" level log with a meaningful message if trades are found.

         4. Lastly, return tradesByUsername object.

         **/

        //return null;
        }
}
