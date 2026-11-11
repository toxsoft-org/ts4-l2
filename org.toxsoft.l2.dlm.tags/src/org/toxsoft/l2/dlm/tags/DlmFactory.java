package org.toxsoft.l2.dlm.tags;

import org.toxsoft.core.tslib.utils.errors.*;
import org.toxsoft.l2.lib.api.module.*;
import org.toxsoft.l2.lib.api.module.dlm.*;
import org.toxsoft.l2.lib.impl.*;
import org.toxsoft.l2.lib.impl.comps.*;

/**
 * Фабрика модуля opc-моста.
 *
 * @author max
 */
public class DlmFactory
    extends L2AbstractModuleFactory<L2AbstractDlm> {

  /**
   * Constructor.
   *
   * @param aCompKind {@link EL2ComponentKind} - the component kind
   * @param aId String - factory ID (an IDpath)
   * @param aName String - factory short name
   * @param aDescription String - factory description
   * @throws TsNullArgumentRtException any argument = <code>null</code>
   * @throws TsIllegalArgumentRtException ID is not an IDpath
   */
  public DlmFactory( EL2ComponentKind aCompKind, String aId, String aName, String aDescription ) {
    super( aCompKind, aId, aName, aDescription );

  }

  @Override
  protected L2AbstractDlm doDoCreate( L2AbstractComponent<L2AbstractModule> aOwner, L2ModuleConfig aConfig ) {
    return new OpcBridgeDlm( aOwner, aConfig );
  }

}
