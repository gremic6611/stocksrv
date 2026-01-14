package cz.gremic.stocksrv.service;

import java.time.LocalTime;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.springframework.grpc.server.service.GrpcService;

import cz.gremic.stokdata.StockReq;
import cz.gremic.stokdata.StockResp;
import cz.gremic.stokdata.StockTradingServiceGrpc.StockTradingServiceImplBase;
import io.grpc.stub.StreamObserver;

@GrpcService
public class StockServiceImpl extends StockTradingServiceImplBase {
	
	@Override
	public void getPrice(StockReq request, StreamObserver<StockResp> responseObserver) {
		String symbol = request.getSymbol();
		StockResp response = StockResp.newBuilder().setSymbol(symbol).setPrice(100d).setTimestamp(LocalTime.now().toString()).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
	
	@Override
	public void subscribeStockPriceStream(cz.gremic.stokdata.StockReq request,
			io.grpc.stub.StreamObserver<cz.gremic.stokdata.StockResp> responseObserver) {
		String symbol = request.getSymbol();

		for (int i = 0; i < 10; i++) {
			try {
				StockResp response = StockResp.newBuilder().setSymbol(symbol).setPrice(new Random().nextDouble(0, 200))
						.setTimestamp(LocalTime.now().toString()).build();
				responseObserver.onNext(response);
				System.out.println("Trace - " +symbol+ "returning price "+response.getPrice());	
				TimeUnit.SECONDS.sleep(1L);
			} catch (InterruptedException e) {
				e.printStackTrace();
				System.err.println("Error "+e);
				
			}
		}
		System.out.println("Trace - stream complete");
		responseObserver.onCompleted();
		
	}

}
