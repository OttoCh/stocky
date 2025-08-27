/**
 * This module is core inventory management feature
 * <p>
 *     Since inventory must have dependencies on tag, we allow this dependency in the module definition.
 * </p>
 *
 * @since 1.0
 * @author Otto
 * @version 1.0
 */

@org.springframework.modulith.ApplicationModule(
//        allowedDependencies = {"inventory", "inventoryService"}
)
package com.ebonycarp.stocky.buysell;