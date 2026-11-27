package com.pccw.insight.is.ws.rest;

import java.util.ArrayList;
import java.util.List;

// import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.pccw.insight.is.exchange.ExportCSVResponse;
import com.pccw.insight.is.exchange.InvStatusListResponse;
import com.pccw.insight.is.exchange.MatchedCostItemListResponse;
import com.pccw.insight.is.util.exception.InsightApplicationException;

@ExtendWith(MockitoExtension.class)
class InvSettleTest {

	@Mock
	InvSettleController isController;

	@Test
	void export() {
		try {
			List<Integer> inList = new ArrayList<Integer> ();
			inList.add(new Integer(586055));
			List<ExportCSVResponse> response = isController.export(inList);
			System.out.println("========================================================= export ==============================================================");
			System.out.print(response);
//			assertNotNull(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCostItemList() {
		try {
			MatchedCostItemListResponse response = isController.getCostItemList(new Integer(586055), null, new Boolean("false"), "", 0, 100, "", "", new Boolean("false"));
			System.out.println("========================================================= getCostItemList ==============================================================");
			System.out.print(response);
//			assertNotNull(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getInvoiceStatus() {
		try {
			InvStatusListResponse response = isController.getInvoiceStatus();
			System.out.println("========================================================= isController ==============================================================");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
}
