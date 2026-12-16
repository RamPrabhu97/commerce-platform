package com.commerce.product_service.dto;

import java.math.BigDecimal;

public class ProductRequest {

	private String productName;

	private BigDecimal price;

	private int qty;

	public ProductRequest(String productName, BigDecimal price, int qty) {
		super();
		this.productName = productName;
		this.price = price;
		this.qty = qty;
	}

	/**
	 * @return the productName
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * @param productName the productName to set
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * @return the price
	 */
	public BigDecimal getPrice() {
		return price;
	}

	/**
	 * @param price the price to set
	 */
	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	/**
	 * @return the qty
	 */
	public int getQty() {
		return qty;
	}

	/**
	 * @param qty the qty to set
	 */
	public void setQty(int qty) {
		this.qty = qty;
	}

	@Override
	public String toString() {
		return "ProductRequest [productName=" + productName + ", price=" + price + ", qty=" + qty + "]";
	}

}
