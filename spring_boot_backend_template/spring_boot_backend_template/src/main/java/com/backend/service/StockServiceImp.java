package com.backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.backend.dto.StockRequestDTO;
import com.backend.dto.StockResponseDTO;
import com.backend.entities.Stock;
import com.backend.exception.DuplicateResourceException;
import com.backend.exception.StockNotFoundException;
import com.backend.repository.StockRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockServiceImp implements StockService {


    private final StockRepository stockRepository;



    @Override
    public StockResponseDTO addStock(StockRequestDTO stockDTO) {


        // Check duplicate stock symbol
        if (stockRepository.existsBySymbol(stockDTO.getSymbol())) {

            throw new DuplicateResourceException(
                    "Stock Symbol already exists"
            );
        }


        Stock stock = new Stock();

        stock.setCompanyName(stockDTO.getCompanyName());
        stock.setSymbol(stockDTO.getSymbol());
        stock.setCurrentPrice(stockDTO.getCurrentPrice());


        Stock savedStock = stockRepository.save(stock);


        return convertToDTO(savedStock);
    }




    @Override
    public List<StockResponseDTO> getAllStocks() {


        return stockRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }





    @Override
    public StockResponseDTO getStockById(Long id) {


        Stock stock = stockRepository.findById(id)
                .orElseThrow(() ->

                        new StockNotFoundException(
                                "Stock not found with id : " + id
                        )
                );


        return convertToDTO(stock);
    }





    @Override
    public StockResponseDTO updateStock(
            Long id,
            StockRequestDTO stockDTO) {


        Stock stock = stockRepository.findById(id)
                .orElseThrow(() ->

                        new StockNotFoundException(
                                "Stock not found with id : " + id
                        )
                );



        // Check symbol duplicate while updating
        if (!stock.getSymbol().equals(stockDTO.getSymbol())
                && stockRepository.existsBySymbol(stockDTO.getSymbol())) {


            throw new DuplicateResourceException(
                    "Stock Symbol already exists"
            );
        }



        stock.setCompanyName(stockDTO.getCompanyName());
        stock.setSymbol(stockDTO.getSymbol());
        stock.setCurrentPrice(stockDTO.getCurrentPrice());



        Stock updatedStock = stockRepository.save(stock);


        return convertToDTO(updatedStock);
    }





    @Override
    public void deleteStock(Long id) {


        Stock stock = stockRepository.findById(id)
                .orElseThrow(() ->

                        new StockNotFoundException(
                                "Stock not found with id : " + id
                        )
                );


        stockRepository.delete(stock);
    }



    @Override
    public StockResponseDTO updatePrice(Long id, Double price) {


        Stock stock = stockRepository.findById(id)
                .orElseThrow(() ->

                        new StockNotFoundException(
                                "Stock not found with id : " + id
                        )
                );


        stock.setCurrentPrice(price);


        Stock updatedStock = stockRepository.save(stock);


        return convertToDTO(updatedStock);

    }


    private StockResponseDTO convertToDTO(Stock stock) {


        StockResponseDTO dto = new StockResponseDTO();


        dto.setStockId(stock.getId());
        dto.setCompanyName(stock.getCompanyName());
        dto.setSymbol(stock.getSymbol());
        dto.setCurrentPrice(stock.getCurrentPrice());


        return dto;
    }

}